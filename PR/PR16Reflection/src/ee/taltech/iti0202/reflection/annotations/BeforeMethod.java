package ee.taltech.iti0202.reflection.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a method that must run before every test invocation.
 * <p>
 * For a parameterized test this means before every data row, not just once before the method.
 * This annotation is read through reflection during test execution.
 * In this exercise it must therefore target methods and remain available at runtime.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
public @interface BeforeMethod { }
