package ee.taltech.iti0202.exam.drones;

/**
 * Scout drone that scans the surrounding area.
 */
public class ScoutDrone extends Drone {

    private int ajakulu = 10;

    /**
     * Creates a new scout drone.
     *
     * @param name drone name
     * @param batteryLevel initial battery level
     */
    public ScoutDrone(String name, int batteryLevel) {
        super(name, batteryLevel);
        this.type = "Scout";
    }

    @Override
    public int getTaskCost() {
        return ajakulu;
    }

    @Override
    public String performTask() {
        if (this.getBatteryLevel() < this.getTaskCost()) {
            return "Not enough battery for scouting.";
        } else {
            this.useBattery(ajakulu);
            return "Scout drone " + this.getName() + " scanned the area.";
        }
    }

    @Override
    public String getType() {
        return this.type;
    }

    /**
     * In danger mode (radio silence), returns null instead of the status report.
     *
     * @return last report, or null if in radio silence
     */
    @Override
    public String getLastReport() {
        if (this.isDangerMode()) {
            return null;
        } else {
            if (reports.isEmpty()) {
                return null;
            }

            return this.reports.getLast();
        }
    }
}
