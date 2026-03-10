package ee.taltech.iti0202.weatherapp.observer;

/**
 * Observable side of the Observer pattern.
 *
 * Objects implementing this interface can register Observers and notify them when their state changes.
 */
public interface Observable {

    /**
     * Register an observer that will receive future updates.
     * Multiple observers may be registered.
     *
     * @param observer observer to be notified about updates
     */
    void registerObserver(Observer observer);

    /**
     * Notify all registered observers.
     * This method is expected to be called by the observable implementation
     * automatically after new data arrives.
     */
    void notifyObservers();
}

