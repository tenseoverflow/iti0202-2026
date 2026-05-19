package ee.taltech.iti0202.reflection.annotations;

/**
 * Marks a test method that should appear in the report but should not run.
 * <p>
 * A disabled test produces one {@code DISABLED} result with this annotation's reason.
 * Lifecycle methods and data providers are not invoked for disabled tests.
 * <p>
 * This annotation is read through reflection during test execution.
 * In this exercise it must therefore target methods and remain available at runtime.
 */
// TODO: add the correct @Target and @Retention.
public @interface Disabled {
    /**
     * Returns the reason why the test is disabled.
     *
     * @return the disabled reason
     */
    String value() default "";
}
