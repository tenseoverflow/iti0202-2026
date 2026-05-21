package ee.taltech.iti0202.reflection.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a test method that should appear in the report but should not run.
 * <p>
 * A disabled test produces one {@code DISABLED} result with this annotation's reason.
 * Lifecycle methods and data providers are not invoked for disabled tests.
 * <p>
 * This annotation is read through reflection during test execution.
 * In this exercise it must therefore target methods and remain available at runtime.
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Disabled {
    /**
     * Returns the reason why the test is disabled.
     *
     * @return the disabled reason
     */
    String value() default "";
}
