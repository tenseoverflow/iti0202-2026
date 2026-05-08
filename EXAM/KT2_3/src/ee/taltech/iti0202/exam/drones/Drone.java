package ee.taltech.iti0202.exam.drones;

/**
 * Abstract base class for all space drones.
 */
public abstract class Drone implements DroneObserver {

    /**
     * Creates a new drone.
     *
     * @param name drone name
     * @param batteryLevel initial battery level (0-100)
     */
    protected Drone(String name, int batteryLevel) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Returns the drone name.
     *
     * @return drone name
     */
    public String getName() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Returns the current battery level.
     *
     * @return battery level in percent
     */
    public int getBatteryLevel() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Charges the drone battery, but never above 100.
     *
     * @param amount amount of battery to add (must be positive)
     */
    public void charge(int amount) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Returns the battery cost of the drone's main task.
     *
     * @return task battery cost
     */
    public abstract int getTaskCost();

    /**
     * Makes the drone perform its main task.
     *
     * @return text describing the result
     */
    public abstract String performTask();

    /**
     * Returns the drone type name.
     *
     * @return drone type
     */
    public abstract String getType();

    /**
     * Returns the last status report, or null if no report has been made.
     *
     * @return last status report
     */
    public String getLastReport() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Returns whether the drone is in danger mode.
     *
     * @return true if danger mode is active
     */
    public boolean isDangerMode() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Reacts to a signal from the mothership.
     * "CHARGE" restores 25 battery (capped at 100).
     * "STATUS" stores a status report.
     *
     * @param signal the signal string
     */
    @Override
    public void onSignal(String signal) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Uses the given amount of battery if enough is available.
     *
     * @param amount battery to use
     * @return true if battery was used, false otherwise
     */
    protected boolean useBattery(int amount) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
