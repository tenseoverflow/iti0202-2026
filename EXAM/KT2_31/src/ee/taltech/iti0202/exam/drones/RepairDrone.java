package ee.taltech.iti0202.exam.drones;

/**
 * Repair drone that fixes space station modules.
 */
public class RepairDrone extends Drone {
    private int ajakulu = 15;

    /**
     * Creates a new repair drone.
     *
     * @param name drone name
     * @param batteryLevel initial battery level
     */
    public RepairDrone(String name, int batteryLevel) {
        super(name, batteryLevel);
        this.type = "Repair";

    }

    @Override
    public int getTaskCost() {
        return ajakulu;
    }

    @Override
    public String performTask() {
        if (this.isDangerMode()) {
            return "Cargo drone " + this.getName() + " has returned to mothership.";
        } else if (this.getTaskCost() > this.getBatteryLevel()) {
            return "Not enough battery for cargo delivery.";
        } else {
            this.useBattery(this.getTaskCost());
            return "Cargo drone " + this.getName() + " delivered supplies.";
        }
    }

    @Override
    public String getType() {
        return this.type;
    }
}
