package ee.taltech.iti0202.concurrency.warehouse;

public class Warehouse {

    private final int id;
    private int stock;

    /**
     * Creates a warehouse with the given ID and initial stock.
     *
     * @param id    unique identifier used to establish lock ordering
     * @param stock initial stock level
     */
    public Warehouse(int id, int stock) {
        this.id = id;
        this.stock = stock;
    }

    /**
     * Returns the warehouse ID.
     *
     * @return warehouse ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the current stock level.
     *
     * @return current stock
     */
    public int getStock() {
        return stock;
    }

    /**
     * Transfers {@code amount} units of stock to {@code other}.
     * Does nothing if this warehouse does not have enough stock.
     *
     * @param other  The warehourse where the transfer is targeted to
     * @param amount How much of stock to transfer over
     */
    public void transferTo(Warehouse other, int amount) {
        // järjestame lukke
        Warehouse first = this.getId() < other.getId() ? this : other;
        Warehouse second = this.getId() < other.getId() ? other : this;

        synchronized (first) {
            synchronized (second) {
                if (this.stock >= amount) {
                    this.stock -= amount;
                    other.stock += amount;
                }
            }
        }
    }

    // Run this after implementing TransferWorker.
    // Before the fix, the workers deadlock and the watchdog thread terminates the JVM
    // after 5 seconds so the demo is reproducible without manual kill. After the fix,
    // the workers finish well under that and the final stock counts print normally.
    public static void main(String[] args) throws InterruptedException {
        Warehouse a = new Warehouse(1, 1000);
        Warehouse b = new Warehouse(2, 1000);

        Thread watchdog = new Thread(() -> {
            try {
                Thread.sleep(5_000);
                System.err.println("deadlock detected — exiting");
                System.exit(1);
            } catch (InterruptedException ignored) {
            }
        }, "deadlock-watchdog");
        watchdog.setDaemon(true);
        watchdog.start();

        TransferWorker t1 = new TransferWorker(a, b, 1, 1000);
        TransferWorker t2 = new TransferWorker(b, a, 1, 1000);

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println(a.getStock());   // 1000
        System.out.println(b.getStock());   // 1000
    }
}
