package ee.taltech.iti0202.reflection.internal;

/**
 * Marker exception type used as the default value of {@code @MyTest.expected()}.
 */
public final class NoException extends Throwable {

    /**
     * Marker type used in annotations when no exception is expected.
     */
    private NoException() {
    }
}
