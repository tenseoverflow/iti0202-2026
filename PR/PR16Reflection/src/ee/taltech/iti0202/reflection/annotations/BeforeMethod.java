package ee.taltech.iti0202.reflection.annotations;

/**
 * Marks a method that must run before every test invocation.
 * <p>
 * For a parameterized test this means before every data row, not just once before the method.
 * This annotation is read through reflection during test execution.
 * In this exercise it must therefore target methods and remain available at runtime.
 */
// TODO: add the correct @Target and @Retention.
public @interface BeforeMethod {
}
