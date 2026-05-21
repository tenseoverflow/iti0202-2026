package ee.taltech.iti0202.reflection.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a method that provides rows of arguments for a parameterized test.
 * <p>
 * A provider method returns {@code Object[][]}; each inner array is one invocation's arguments.
 * Tests refer to providers by {@link #value()}, not by the provider method's Java name.
 * <p>
 * This annotation is read through reflection during test execution.
 * In this exercise it must therefore target methods and remain available at runtime.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
public @interface DataProvider {
    /**
     * Returns the name that tests use to reference this provider.
     *
     * @return the provider name
     */
    String value();
}
