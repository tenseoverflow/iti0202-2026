package ee.taltech.iti0202.exam.drones;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class for all space drones.
 */
public abstract class Drone implements DroneObserver {
    private final String name;
    private int batteryLevel;
    protected final List<String> reports = new ArrayList<>();
    protected String type;
    private boolean dangerMode = false;

    /**
     * Creates a new drone.
     *
     * @param name drone name
     * @param batteryLevel initial battery level (0-100)
     */
    protected Drone(String name, int batteryLevel) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (batteryLevel > 100 || batteryLevel < 0) {
            throw new IllegalArgumentException();
        }

        this.name = name;
        this.batteryLevel = batteryLevel;
    }

    /**
     * Returns the drone name.
     *
     * @return drone name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the current battery level.
     *
     * @return battery level in percent
     */
    public int getBatteryLevel() {
        return batteryLevel;
    }

    /**
     * Charges the drone battery, but never above 100.
     *
     * @param amount amount of battery to add (must be positive)
     */
    public void charge(int amount) {
        if (amount > 100 || amount <= 0) {
            throw new IllegalArgumentException();
        }

        if (batteryLevel + amount > 100) {
            batteryLevel = 100;
        } else {
            batteryLevel += amount;
        }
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
        if (reports.isEmpty()) {
            return null;
        }

        return reports.getLast();
    }

    /**
     * Returns whether the drone is in danger mode.
     *
     * @return true if danger mode is active
     */
    public boolean isDangerMode() {
        return this.dangerMode;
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
        if (signal.equals("CHARGE")) {
            this.charge(25);
        } else if (signal.equals("STATUS")) {
            reports.add(this.getType() + " drone " + this.getName() + ": battery " + this.getBatteryLevel() + "%");
        } else if (signal.equals("DANGER")) {
            if (dangerMode) {
                this.dangerMode = false;
            } else {
                this.dangerMode = true;
            }
        }
    }

    /**
     * Uses the given amount of battery if enough is available.
     *
     * @param amount battery to use
     * @return true if battery was used, false otherwise
     */
    protected boolean useBattery(int amount) {
        if (amount > 100 || amount < 0) {
            return false;
        }
        if (batteryLevel < amount) {
            return false;
        }

        this.batteryLevel -= amount;
        return true;
    }
}
