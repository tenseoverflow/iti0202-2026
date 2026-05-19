package ee.taltech.iti0202.reflection.annotations;

/**
 * Marks a method that must run after every test invocation.
 * <p>
 * For a parameterized test this means after every data row, not just once after the method.
 * This annotation is read through reflection during test execution.
 * In this exercise it must therefore target methods and remain available at runtime.
 */
// TODO: add the correct @Target and @Retention.
public @interface AfterMethod {
}
