package ee.taltech.iti0202.prototype;

/**
 * Prototype interface for creating copies of objects.
 * This is a custom interface that avoids the pitfalls of Java's Cloneable.
 *
 * @param <T> the type of object this prototype creates
 */
public interface Prototype<T> {
    /**
     * Creates and returns a copy of this object.
     * The precise meaning of "copy" may depend on the class of the object.
     * The general intent is that, for any object x:
     * - x.copy() != x (different object reference)
     * - x.copy().equals(x) (logically equivalent)
     * - x.copy().getClass() == x.getClass() (same type)
     *
     * @return a copy of this object
     */
    T clone();
}
