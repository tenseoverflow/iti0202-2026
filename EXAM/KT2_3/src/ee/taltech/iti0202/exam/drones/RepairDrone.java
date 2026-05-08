package ee.taltech.iti0202.exam.drones;

/**
 * Repair drone that fixes space station modules.
 */
public class RepairDrone extends Drone {

    /**
     * Creates a new repair drone.
     *
     * @param name drone name
     * @param batteryLevel initial battery level
     */
    public RepairDrone(String name, int batteryLevel) {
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
