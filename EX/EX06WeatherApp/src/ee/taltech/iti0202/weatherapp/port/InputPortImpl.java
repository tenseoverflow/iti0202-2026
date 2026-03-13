package ee.taltech.iti0202.weatherapp.port;

import ee.taltech.iti0202.weatherapp.measurement.Measurement;
import ee.taltech.iti0202.weatherapp.observer.Observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Default implementation of InputPort.
 * Stores the last written Measurement and notifies registered Observers
 * when new data is written.
 *
 * @param <T> concrete measurement type accepted by this port.
 */
public class InputPortImpl<T extends Measurement> implements InputPort<T> {

    T lastWritten;
    List<Observer> observables = new ArrayList<>();

    public InputPortImpl() {
    }

    /**
     * Write data to the port.
     *
     * @param data data to write
     */
    @Override
    public void writeTo(final T data) {
        lastWritten = data;
        this.notifyObservers();
    }

    /**
     * Read data from the port.
     * <p>
     * Returns the exact same object reference that was last written.
     * The port does not create copies of the data.
     *
     * @return previously written data instance
     */
    @Override
    public T readFrom() {
        return lastWritten;
    }

    /**
     * Register an observer object.
     *
     * @param observer observer that will be notified every time new data is written
     */
    @Override
    public void registerObserver(final Observer observer) {
        observables.add(observer);
    }

    /**
     * Notify all registered observers that new data has arrived.
     */
    @Override
    public void notifyObservers() {
        for (Observer observer : observables) {
            observer.onDataAvailable();
        }
    }
}

