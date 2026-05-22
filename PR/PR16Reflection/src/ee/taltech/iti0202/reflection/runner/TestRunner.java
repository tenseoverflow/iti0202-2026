package ee.taltech.iti0202.reflection.runner;

import ee.taltech.iti0202.reflection.annotations.AfterMethod;
import ee.taltech.iti0202.reflection.annotations.BeforeMethod;
import ee.taltech.iti0202.reflection.annotations.DataProvider;
import ee.taltech.iti0202.reflection.annotations.Disabled;
import ee.taltech.iti0202.reflection.annotations.MyTest;
import ee.taltech.iti0202.reflection.internal.NoException;
import ee.taltech.iti0202.reflection.report.TestReport;
import ee.taltech.iti0202.reflection.report.TestResult;
import ee.taltech.iti0202.reflection.report.TestStatus;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Small annotation-driven test runner.
 * <p>
 * The overall execution pipeline is already scaffolded.
 * You have to complete the helper methods so that annotations start controlling runtime behavior.
 * Sections that need to be completed are marked with a TODO.
 */
public class TestRunner {

    /**
     * Runs all tests from the given classes without group filtering.
     *
     * @param testClassNames fully qualified test class names
     * @return the collected test report
     */
    public TestReport runTests(List<String> testClassNames) {
        return runTests(testClassNames, Set.of());
    }

    /**
     * Runs all matching tests from the given classes and collects the results.
     * <p>
     * Execution policy:
     * - classes are processed in the order given by the caller
     * - inside one class, tests are discovered in alphabetical order by method name
     * - dependency ordering is applied on top of that alphabetical base order
     * - only methods declared in the inspected class need to be considered
     *
     * @param testClassNames fully qualified test class names
     * @param groupsToRun    groups that are allowed to run; an empty collection means all groups
     * @return the collected test report
     */
    public TestReport runTests(List<String> testClassNames, Collection<String> groupsToRun) {
        TestReport report = new TestReport();
        Set<String> requestedGroups = new HashSet<>(groupsToRun);

        for (String testClassName : testClassNames) {
            runSingleClass(testClassName, requestedGroups, report);
        }

        return report;
    }

    /**
     * Runs all tests from a single class.
     * <p>
     * Current workflow:
     * 1. Load the class and create its instance.
     * 2. Find lifecycle methods, data providers, and test methods.
     * 3. Order tests by dependencies, starting from alphabetical method order.
     * 4. Skip tests that do not match the selected groups. They do not need a report entry.
     * 5. Skip disabled tests and add a {@code DISABLED} report entry.
     * 6. Skip tests whose dependency did not pass and add a {@code SKIPPED} report entry.
     * 7. Resolve invocation rows and execute each invocation.
     * 8. After all invocations of one method, collapse them into one method-level status:
     * if any invocation failed, the method counts as {@code FAILED}; otherwise it counts as {@code PASSED}.
     *
     * @param testClassName the fully qualified class name
     * @param groupsToRun   the groups that may run
     * @param report        the shared report where results are added
     */
    private void runSingleClass(String testClassName, Set<String> groupsToRun, TestReport report) {
        Class<?> testClass = loadTestClass(testClassName);
        Object testInstance = createTestInstance(testClass);
        Method beforeMethod = findLifecycleMethod(testClass, BeforeMethod.class);
        Method afterMethod = findLifecycleMethod(testClass, AfterMethod.class);
        Map<String, Method> dataProviders = findDataProviders(testClass);
        List<Method> testMethods = findTestMethods(testClass);
        Map<String, Method> indexedTests = indexTests(testMethods);
        List<Method> orderedTests = orderTestsByDependencies(testMethods, indexedTests);
        Map<String, TestStatus> methodStatuses = new HashMap<>();

        for (Method testMethod : orderedTests) {
            if (!shouldRunInGroups(testMethod, groupsToRun)) {
                continue;
            }

            Disabled disabled = testMethod.getAnnotation(Disabled.class);
            if (disabled != null) {
                report.add(new TestResult(testClass.getSimpleName(), testMethod.getName(), TestStatus.DISABLED,
                        disabled.value()));
                methodStatuses.put(testMethod.getName(), TestStatus.DISABLED);
                continue;
            }

            String failedDependency = findFailedDependency(testMethod, methodStatuses);
            if (failedDependency != null) {
                report.add(new TestResult(testClass.getSimpleName(), testMethod.getName(), TestStatus.SKIPPED,
                        "Dependency did not pass: " + failedDependency));
                methodStatuses.put(testMethod.getName(), TestStatus.SKIPPED);
                continue;
            }

            List<Object[]> argumentRows = getInvocationArguments(dataProviders, testInstance, testMethod);
            boolean useInvocationIndex = !testMethod.getAnnotation(MyTest.class).dataProvider().isBlank();
            TestStatus overallStatus = TestStatus.PASSED;

            for (int index = 0; index < argumentRows.size(); index++) {
                TestResult result =
                        runSingleInvocation(testClass.getSimpleName(), testInstance, beforeMethod, afterMethod,
                                testMethod, argumentRows.get(index), useInvocationIndex ? index : -1);
                report.add(result);

                if (result.status() == TestStatus.FAILED) {
                    overallStatus = TestStatus.FAILED;
                }
            }

            methodStatuses.put(testMethod.getName(), overallStatus);
        }
    }

    /**
     * Loads a test class from its fully qualified name.
     * <p>
     * This helper is responsible only for name-to-class lookup.
     * If reflection throws an exception, wrap it in a runtime exception.
     *
     * @param testClassName the class name to load
     * @return the loaded class
     */
    private Class<?> loadTestClass(String testClassName) {
        try {
            return Class.forName(testClassName);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Creates a new instance of the given test class.
     * <p>
     * You may assume that the provided classes have a zero-argument constructor.
     * If reflection throws an exception, wrap it in a runtime exception.
     *
     * @param testClass the test class to instantiate
     * @return a new instance of that class
     */
    private Object createTestInstance(Class<?> testClass) {
        try {
            Constructor<?> temp = testClass.getDeclaredConstructor();

            return temp.newInstance();
            // @formatter:off
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException
                 | InvocationTargetException e) {
            // @formatter:on
            throw new RuntimeException(e);
        }
    }

    /**
     * Finds a declared lifecycle method (BeforeEach/AfterEach) with the given annotation from the test class.
     * <p>
     * Return {@code null} when the class does not define such a method.
     * Make the returned method accessible so private methods could also be used.
     * You may assume that the provided classes define at most one method of each lifecycle type.
     * Only inspect methods declared directly in the given class.
     *
     * @param testClass       the class to inspect
     * @param annotationClass the lifecycle annotation to search for
     * @return the matching lifecycle method or {@code null}
     */
    private Method findLifecycleMethod(Class<?> testClass, Class<? extends Annotation> annotationClass) {
        for (Method method : testClass.getDeclaredMethods()) {
            if (method.isAnnotationPresent(annotationClass)) {
                method.setAccessible(true);
                return method;
            }
        }
        return null;
    }

    /**
     * Finds all methods annotated with {@code @DataProvider} and indexes them by provider name.
     * <p>
     * The map key must be the annotation value, not the Java method name.
     * Make provider methods accessible before storing them, because tests may use non-public helpers.
     * Only inspect methods declared directly in the given class.
     *
     * @param testClass the class to inspect
     * @return a map from provider name to provider method
     */
    private Map<String, Method> findDataProviders(Class<?> testClass) {
        var temp = new HashMap<String, Method>();
        for (Method method : testClass.getDeclaredMethods()) {
            method.setAccessible(true);
            if (method.isAnnotationPresent(DataProvider.class)) {
                temp.put(method.getAnnotation(DataProvider.class).value(), method);
            }
        }
        return temp;
    }

    /**
     * Finds all methods annotated with {@code @MyTest}.
     * <p>
     * Return them in alphabetical order by Java method name and make them accessible before returning.
     * Only inspect methods declared directly in the given class.
     *
     * @param testClass the class to inspect
     * @return the discovered test methods
     */
    private List<Method> findTestMethods(Class<?> testClass) {
        var temp = new ArrayList<Method>();
        for (Method method : testClass.getDeclaredMethods()) {
            method.setAccessible(true);
            if (method.isAnnotationPresent(MyTest.class)) {
                temp.add(method);
            }
        }
        return temp.stream().sorted(Comparator.comparing(Method::getName)).toList();
    }

    /**
     * Creates a lookup map for test methods by method name.
     * <p>
     * This makes dependency resolution easier later.
     * You may assume that the provided test classes do not use overloaded {@code @MyTest} method names.
     *
     * @param testMethods the discovered test methods
     * @return a map from method name to method
     */
    private Map<String, Method> indexTests(List<Method> testMethods) {
        var temp = new HashMap<String, Method>();
        for (var method : testMethods) {
            temp.put(method.getName(), method);
        }
        return temp;
    }

    /**
     * Returns the test methods in dependency-safe order.
     * <p>
     * If method {@code B} depends on {@code A}, then {@code A} must appear before {@code B}.
     * If {@code C} depends on {@code B} and {@code B} depends on {@code A}, then the order should be {@code A, B, C}.
     * Start from the alphabetical method order returned by {@link #findTestMethods(Class)}.
     * For deterministic behavior, visit tests in that order and recursively add dependencies
     * before adding the current method (sort of like depth-first search).
     * You might need to keep a set of already "visited/completed tests" to avoid
     * running a test multiple times.
     * When one test declares multiple dependencies, visit them in the annotation-declared order.
     * You may assume dependencies are valid method names and there are no dependency cycles.
     * Creating new helper methods for this step can be very useful.
     *
     * @param testMethods  the discovered test methods
     * @param indexedTests a lookup map from method name to method
     * @return the ordered test methods
     */
    private List<Method> orderTestsByDependencies(List<Method> testMethods, Map<String, Method> indexedTests) {
        List<Method> temp = new ArrayList<>();
        Set<String> already = new HashSet<>();

        for (Method method : testMethods) {
            visit(method, temp, already, indexedTests);
        }

        return temp;
    }

    private void visit(Method method, List<Method> finaly, Set<String> already, Map<String, Method> indexedTests) {
        if (already.contains(method.getName())) {
            return;
        }

        var dependencies = method.getAnnotation(MyTest.class).dependsOnMethods();

        for (var dependency : dependencies) {
            var dependencyMethod = indexedTests.get(dependency);

            visit(dependencyMethod, finaly, already, indexedTests);
        }

        already.add(method.getName());
        finaly.add(method);
    }

    /**
     * Decides whether the given test should run for the selected groups.
     * <p>
     * When no groups are requested, every test should run.
     * When groups are requested, run the test only if it has at least one matching group.
     * Group filtering happens before disabled and dependency checks. A filtered-out test does
     * not create a report row and does not count as passed for dependent tests.
     *
     * @param testMethod  the test method to inspect
     * @param groupsToRun the allowed groups
     * @return {@code true} when the test should run
     */
    private boolean shouldRunInGroups(Method testMethod, Set<String> groupsToRun) {
        if (groupsToRun == null || groupsToRun.isEmpty()) {
            return true;
        }

        var annotation = testMethod.getAnnotation(MyTest.class);

        for (var testy : annotation.groups()) {
            if (groupsToRun.contains(testy)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks whether any dependency of the given test did not pass.
     * <p>
     * Return the first failed dependency name, or {@code null} when all dependencies passed.
     * A dependency counts as satisfied only when its method-level status is {@code PASSED}.
     * Check dependency names in the order declared in {@code @MyTest.dependsOnMethods()}.
     *
     * @param testMethod     the test method whose dependencies are checked
     * @param methodStatuses the already known method-level statuses
     * @return the first failing dependency name or {@code null}
     */
    private String findFailedDependency(Method testMethod, Map<String, TestStatus> methodStatuses) {
        var annotation = testMethod.getAnnotation(MyTest.class);

        for (var anno : annotation.dependsOnMethods()) {
            if (methodStatuses.get(anno) != TestStatus.PASSED) {
                return anno;
            }
        }
        return null;
    }

    /**
     * Resolves the argument rows for one test method.
     * <p>
     * Behaviour:
     * - if the test does not use a data provider, return a list containing only a zero-length Object array.
     * - if the test uses a data provider, invoke the provider on the current test instance and
     * cast the result to {@code (Object[][])}.
     * - return the list of entries in {@code Object[][]}, preserving the provider's row order,
     * {@code Arrays.asList(entries)} can help here
     * <p>
     * You may assume that the provider exists and returns a correctly shaped {@code Object[][]}.
     * If reflection throws an exception, wrap it in a runtime exception.
     *
     * @param dataProviders all providers found in the class
     * @param testInstance  the class instance used for provider invocation
     * @param testMethod    the test method whose arguments are needed
     * @return a list of argument rows
     */
    private List<Object[]> getInvocationArguments(Map<String, Method> dataProviders, Object testInstance,
                                                  Method testMethod) {
        var dataProvider = testMethod.getAnnotation(MyTest.class).dataProvider();

        if (dataProviders == null || dataProviders.isEmpty() || dataProvider == null || dataProvider.isBlank()) {
            List<Object[]> theArray = new ArrayList<>();
            theArray.add(new Object[0]);
            return theArray;
        }

        var dataProviderMethod = dataProviders.get(dataProvider);

        try {
            var objecti = (Object[][]) dataProviderMethod.invoke(testInstance);

            return new ArrayList<>(Arrays.asList(objecti));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Runs one concrete invocation of a test method.
     * <p>
     * A single invocation means:
     * - running {@code @BeforeMethod} if provided
     * - invoking the test method with the provided arguments
     * - evaluating success against the expected exception
     * - running {@code @AfterMethod} if provided
     * <p>
     * Failure precedence:
     * - if {@code @BeforeMethod} throws, return {@code FAILED} immediately and do not run the test body
     * or {@code @AfterMethod}
     * - if the test body fails, keep that failure as the main result
     * - if {@code @AfterMethod} throws after an otherwise passing invocation, convert the invocation to {@code FAILED}
     * - if both the test body and {@code @AfterMethod} fail, keep the test body's failure
     * <p>
     * Message formatting:
     * - before-method failures should start with {@code @BeforeMethod:}
     * - after-method failures should start with {@code @AfterMethod:}
     * - to get the proper failure message for these, use {@code describeThrowable(extractCause(exception))}
     * helper method
     * - to get the intended test method name including invocation counts, use the {@code buildMethodName()}
     * helper method
     * - if the main test body throws an InvocationTargetException, extract the internal exception
     * using {@code .getCause()}
     *
     * @param className       the simple class name used in the report
     * @param testInstance    the object on which methods are invoked
     * @param beforeMethod    the lifecycle method to run before the test, or {@code null}
     * @param afterMethod     the lifecycle method to run after the test, or {@code null}
     * @param testMethod      the actual test method to invoke
     * @param arguments       the arguments for this invocation
     * @param invocationIndex the zero-based invocation index, or {@code -1} for a non-parameterised test
     * @return the result of this invocation
     */
    private TestResult runSingleInvocation(String className, Object testInstance, Method beforeMethod,
                                           Method afterMethod, Method testMethod, Object[] arguments,
                                           int invocationIndex) {
        String methodName = buildMethodName(testMethod.getName(), invocationIndex);

        if (beforeMethod != null) {
            try {
                beforeMethod.invoke(testInstance);
            } catch (IllegalAccessException | InvocationTargetException e) {
                return new TestResult(className, methodName, TestStatus.FAILED,
                        "@BeforeMethod: " + describeThrowable(extractCause(e)));
            }
        }

        var annotation = testMethod.getAnnotation(MyTest.class).expected();

        try {
            testMethod.invoke(testInstance, arguments);
            var testResult = evaluateExpectedException(className, methodName, annotation, null);
        } catch (IllegalAccessException | InvocationTargetException e) {
            var testResult = evaluateExpectedException(className, methodName, annotation, e.getCause());
        }

        TestResult testResult = evaluateExpectedException(className, methodName, annotation, null);

        if (afterMethod != null) {
            try {
                afterMethod.invoke(testInstance);
            } catch (IllegalAccessException | InvocationTargetException e) {
                if (testResult.status() == TestStatus.PASSED) {
                    return new TestResult(className, methodName, TestStatus.FAILED,
                            "@AfterMethod: " + describeThrowable(extractCause(e)));
                }
            }
        }

        return testResult;
    }

    /**
     * Converts the thrown exception information into a test result.
     * <p>
     * Rules:
     * - when no exception is expected, the test passes only if nothing was thrown
     * - when an exception is expected, the test passes only if the thrown exception matches that type
     * - an exception subclass (expected is assignable from thrown) also counts as a match
     * <p>
     * Message formatting:
     * - for a passing test, the message should be null
     * - for an unexpected throwable, use the {@code describeThrowable()} method on the throwable
     * - for a missing expected exception, mention {@code Expected exception ...}
     * where ... is the expected exception's simple name
     * - for a wrong exception type, mention {@code Expected ... but got ...}
     * where ... are the exceptions' classes' simple names
     * <p>
     * Compare exception types with assignability so subclasses satisfy the expected type.
     *
     * @param className         the simple class name used in the report
     * @param methodName        the display name used in the report
     * @param expectedException the exception type that counts as success
     * @param thrown            the actual thrown exception, or {@code null}
     * @return the resulting {@code PASSED} or {@code FAILED} result
     */
    private TestResult evaluateExpectedException(String className, String methodName,
                                                 Class<? extends Throwable> expectedException, Throwable thrown) {

        if (expectedException == NoException.class) {
            if (thrown == null) {
                return new TestResult(className, methodName, TestStatus.PASSED, null);
            } else {
                return new TestResult(className, methodName, TestStatus.FAILED, describeThrowable(thrown));
            }
        } else {
            if (thrown == null) {
                return new TestResult(className, methodName, TestStatus.FAILED,
                        "Expected exception " + expectedException.getSimpleName());
            } else if (thrown.getClass() == expectedException || expectedException.isAssignableFrom(
                    thrown.getClass())) {
                return new TestResult(className, methodName, TestStatus.PASSED, null);
            } else {
                return new TestResult(className, methodName, TestStatus.FAILED,
                        "Expected " + expectedException.getSimpleName() + " but got " + thrown.getClass()
                                .getSimpleName());
            }
        }
    }

    /**
     * Builds the method name shown in the report.
     * <p>
     * Parameterized tests should include an invocation index such as {@code myTest[0]}.
     *
     * @param methodName      the Java method name
     * @param invocationIndex the zero-based invocation index, or {@code -1}
     * @return the report display name
     */
    private String buildMethodName(String methodName, int invocationIndex) {
        if (invocationIndex < 0) {
            return methodName;
        }
        return methodName + "[" + invocationIndex + "]";
    }

    /**
     * Returns the original exception cause when reflection wraps it.
     *
     * @param exception the caught exception
     * @return the original cause when available, otherwise the given exception
     */
    private Throwable extractCause(Exception exception) {
        if (exception instanceof InvocationTargetException invocationTargetException
                && invocationTargetException.getCause() != null) {
            return invocationTargetException.getCause();
        }
        return exception;
    }

    /**
     * Formats an exception as a short human-readable message.
     *
     * @param throwable the exception to describe
     * @return the exception description
     */
    private String describeThrowable(Throwable throwable) {
        String message = throwable.getMessage();
        if (message == null || message.isBlank()) {
            return throwable.getClass().getSimpleName();
        }
        return throwable.getClass().getSimpleName() + ": " + message;
    }
}
