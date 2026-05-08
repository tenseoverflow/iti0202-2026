package ee.taltech.iti0202.exam.drones;

/**
 * Observer interface for drones that receive signals from a mothership.
 */
public interface DroneObserver {

    /**
     * Called when the mothership sends a signal.
     *
     * @param signal the signal string
     */
    void onSignal(String signal);
}
