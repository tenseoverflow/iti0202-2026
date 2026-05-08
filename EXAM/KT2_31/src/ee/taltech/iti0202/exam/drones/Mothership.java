package ee.taltech.iti0202.exam.drones;

import java.util.ArrayList;
import java.util.List;

/**
 * Mothership that manages and sends signals to drones.
 */
public class Mothership {

    private List<DroneObserver> observers = new ArrayList<>();

    /**
     * Adds an observer. Ignores null and duplicates.
     *
     * @param observer the observer to add
     */
    public void addObserver(DroneObserver observer) {
        if (observer == null || observers.contains(observer)) {
            return;
        }

        this.observers.add(observer);
    }

    /**
     * Removes an observer.
     *
     * @param observer the observer to remove
     */
    public void removeObserver(DroneObserver observer) {
        this.observers.remove(observer);
    }

    /**
     * Sends a signal to all registered observers.
     *
     * @param signal the signal to send
     */
    public void sendSignal(String signal) {
        for (var obs : observers) {
            obs.onSignal(signal);
        }
    }

    /**
     * Returns the number of registered observers.
     *
     * @return observer count
     */
    public int getObserverCount() {
        return observers.size();
    }
}
