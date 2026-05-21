package ee.taltech.iti0202.reflection.annotations;

import ee.taltech.iti0202.reflection.internal.NoException;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a method as a test method.
 * <p>
 * This annotation is read through reflection during test execution.
 * In this exercise it must therefore target methods and remain available at runtime.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
public @interface MyTest {
    /**
     * Returns the groups this test belongs to.
     * <p>
     * When the runner receives a non-empty group filter, the test runs only if at least
     * one of these group names is present in the requested groups.
     *
     * @return the group names
     */
    String[] groups() default {};

    /**
     * Returns the names of methods that must pass before this test can run.
     * <p>
     * Dependencies are method names from the same class. A dependency is satisfied only
     * when that method's collapsed method-level status is {@code PASSED}.
     *
     * @return dependency method names
     */
    String[] dependsOnMethods() default {};

    /**
     * Returns the exception type that counts as success for this test.
     * <p>
     * {@link NoException} means that no exception is expected. A subclass of the expected
     * exception type also counts as a match.
     *
     * @return the expected exception type
     */
    Class<? extends Throwable> expected() default NoException.class;

    /**
     * Returns the name of the data provider used by this test.
     * <p>
     * An empty string means this is a normal single-invocation test. A non-empty value
     * points to a {@code @DataProvider} method in the same class.
     *
     * @return the provider name or an empty string when not used
     */
    String dataProvider() default "";
}
