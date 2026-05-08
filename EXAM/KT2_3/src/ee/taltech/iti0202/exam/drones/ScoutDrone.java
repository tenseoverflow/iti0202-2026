package ee.taltech.iti0202.exam.drones;

/**
 * Scout drone that scans the surrounding area.
 */
public class ScoutDrone extends Drone {

    /**
     * Creates a new scout drone.
     *
     * @param name drone name
     * @param batteryLevel initial battery level
     */
    public ScoutDrone(String name, int batteryLevel) {
        super(name, batteryLevel);
    }

    @Override
    public int getTaskCost() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public String performTask() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public String getType() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * In danger mode (radio silence), returns null instead of the status report.
     *
     * @return last report, or null if in radio silence
     */
    @Override
    public String getLastReport() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
