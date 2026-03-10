package ee.taltech.iti0202.weatherapp.observer;

/**
 * Observer for the Observer pattern used in the input pipeline.
 *
 * Implementations react to "new data available" events.
 * This method is invoked by an Observable when its state changes.
 */
public interface Observer {

    /**
     * Called automatically by the observable object (e.g. an input port)
     * when new data becomes available.
     * This method must NOT be called manually from application code.
     */
    void onDataAvailable();
}

