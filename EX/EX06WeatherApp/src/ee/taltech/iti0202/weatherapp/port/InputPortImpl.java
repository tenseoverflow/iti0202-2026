package ee.taltech.iti0202.weatherapp.port;

import ee.taltech.iti0202.weatherapp.measurement.Measurement;
import ee.taltech.iti0202.weatherapp.observer.Observer;

/**
 * Default implementation of InputPort.
 * Stores the last written Measurement and notifies registered Observers
 * when new data is written.
 *
 * @param <T> concrete measurement type accepted by this port.
 */
public class InputPortImpl<T extends Measurement> implements InputPort<T> {

    /**
     * Write data to the port.
     *
     * @param data data to write
     */
    @Override
    public void writeTo(final T data) {
        // TODO solution goes here.
    }

    /**
     * Read data from the port.
     *
     * Returns the exact same object reference that was last written.
     * The port does not create copies of the data.
     *
     * @return previously written data instance
     */
    @Override
    public T readFrom() {
        // TODO solution goes here.
        return null;
    }

    /**
     * Register an observer object.
     *
     * @param observer observer that will be notified every time new data is written
     */
    @Override
    public void registerObserver(final Observer observer) {
        // TODO solution goes here.
    }

    /**
     * Notify all registered observers that new data has arrived.
     */
    @Override
    public void notifyObservers() {
        // TODO solution goes here.
    }
}

