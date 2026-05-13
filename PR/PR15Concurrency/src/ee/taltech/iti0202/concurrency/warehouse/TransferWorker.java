package ee.taltech.iti0202.concurrency.warehouse;

public class TransferWorker extends Thread {

    /**
     * Creates a TransferWorker that will transfer {@code amount} units
     * from {@code from} to {@code to} exactly {@code repeatCount} times.
     *
     * @param from        the source warehouse
     * @param to          the destination warehouse
     * @param amount      units to transfer per call
     * @param repeatCount number of times to repeat the transfer
     */
    public TransferWorker(Warehouse from, Warehouse to, int amount, int repeatCount) {
        throw new UnsupportedOperationException();
    }

    /**
     * Runs the transfer {@code repeatCount} times.
     */
    @Override
    public void run() {
        throw new UnsupportedOperationException();
    }
}
