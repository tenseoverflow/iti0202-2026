package ee.taltech.iti0202.exam.drones;

/**
 * Cargo drone that delivers supplies.
 */
public class CargoDrone extends Drone {

    /**
     * Creates a new cargo drone.
     *
     * @param name drone name
     * @param batteryLevel initial battery level
     */
    public CargoDrone(String name, int batteryLevel) {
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
}
