package ee.taltech.iti0202.reflection.support;

import java.util.Objects;

public final class Assert {

    /**
     * Utility class; should not be instantiated.
     */
    private Assert() {
    }

    /**
     * Verifies that two values are equal.
     *
     * @param actual   the actual value
     * @param expected the expected value
     */
    public static void equals(Object actual, Object expected) {
        if (!Objects.equals(actual, expected)) {
            fail("Expected <%s> but got <%s>".formatted(expected, actual));
        }
    }

    /**
     * Verifies that a condition is true.
     *
     * @param condition the condition to check
     */
    public static void isTrue(boolean condition) {
        if (!condition) {
            fail("Expected condition to be true");
        }
    }

    /**
     * Fails the current test immediately.
     *
     * @param message the failure message
     */
    public static void fail(String message) {
        throw new AssertionError(message);
    }

    /**
     * Verifies that the provided code throws the expected exception type.
     *
     * @param code     the code block to run
     * @param expected the expected exception type
     */
    public static void assertThrows(Runnable code, Class<? extends Throwable> expected) {
        try {
            code.run();
        } catch (Throwable throwable) {
            if (expected.isAssignableFrom(throwable.getClass())) {
                return;
            }
            fail("Expected %s but got %s"
                    .formatted(expected.getSimpleName(), throwable.getClass().getSimpleName()));
        }

        fail("Expected %s to be thrown, but nothing was thrown".formatted(expected.getSimpleName()));
    }
}
