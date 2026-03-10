package ee.taltech.iti0202.weatherapp.port;


/**
 * Represents a communication channel for transferring data between different parts of the system.
 * A port can store a single value, which can be written and later retrieved.
 * It is responsible for providing controlled access to the stored data.
 *
 * @param <T> type of transferred data
 */
public interface Port<T> {
    void writeTo(T data);
    T readFrom();
}

