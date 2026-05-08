package ee.taltech.iti0202.exam.drones;

/**
 * Entry point for testing drones.
 */
public class Main {

    /**
     * Main method.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        Mothership mothership = new Mothership();

        Drone scout = new ScoutDrone("Vega", 50);
        Drone cargo = new CargoDrone("Atlas", 10);
        Drone repair = new RepairDrone("Nova", 70);

        mothership.addObserver(scout);
        mothership.addObserver(cargo);
        mothership.addObserver(repair);

        System.out.println(scout.performTask());  // Scout drone Vega scanned the area.
        System.out.println(scout.getBatteryLevel()); // 40

        System.out.println(cargo.performTask());  // Not enough battery for cargo delivery.
        System.out.println(cargo.getBatteryLevel()); // 10

        mothership.sendSignal("CHARGE"); // all drones get +25 battery
        System.out.println(scout.getBatteryLevel()); // 65
        System.out.println(cargo.getBatteryLevel()); // 35
        System.out.println(repair.getBatteryLevel()); // 95

        System.out.println(cargo.performTask());  // Cargo drone Atlas delivered supplies.
        System.out.println(cargo.getBatteryLevel()); // 15

        mothership.sendSignal("STATUS");
        System.out.println(scout.getLastReport());  // Scout drone Vega: battery 65%
        System.out.println(cargo.getLastReport());  // Cargo drone Atlas: battery 15%
        System.out.println(repair.getLastReport()); // Repair drone Nova: battery 95%

        mothership.sendSignal("DANGER");
        System.out.println(scout.isDangerMode());   // true
        mothership.sendSignal("STATUS");
        System.out.println(scout.getLastReport());  // null
        System.out.println(cargo.performTask());    // Cargo drone Atlas has returned to mothership.
        System.out.println(repair.performTask());   // Repair drone Nova is on standby.

        mothership.sendSignal("DANGER");            // toggle off
        System.out.println(repair.performTask());   // Repair drone Nova fixed the station module.
    }
}
