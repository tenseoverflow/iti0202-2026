package ee.taltech.iti0202.exam.drones;

/**
 * Cargo drone that delivers supplies.
 */
public class CargoDrone extends Drone {

    private int ajakulu = 20;

    /**
     * Creates a new cargo drone.
     *
     * @param name drone name
     * @param batteryLevel initial battery level
     */
    public CargoDrone(String name, int batteryLevel) {
        super(name, batteryLevel);
        this.type = "Cargo";

    }

    @Override
    public int getTaskCost() {
        return this.ajakulu;
    }

    @Override
    public String performTask() {
        if (this.isDangerMode()) {
            return "Cargo drone " + this.getName() + " has returned to mothership.";
        } else if (this.getTaskCost() > this.getBatteryLevel()) {
            return "Not enough battery for cargo delivery.";
        } else {
            this.useBattery(ajakulu);
            return "Cargo drone " + this.getName() + " delivered supplies.";
        }
    }

    @Override
    public String getType() {
        return this.type;
    }
}
