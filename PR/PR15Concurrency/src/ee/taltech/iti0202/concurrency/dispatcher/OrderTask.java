package ee.taltech.iti0202.concurrency.dispatcher;

import ee.taltech.iti0202.concurrency.Order;

import java.util.concurrent.Callable;

public class OrderTask implements Callable<Boolean> {
    private final Order order;
    private final OrderProcessor processor;
    private final int maxRetries;

    /**
     * Creates an OrderTask for the given order.
     *
     * @param order      the order to process
     * @param processor  the processor used to attempt fulfilment
     * @param maxRetries the maximum number of retry attempts after the first failure
     */
    public OrderTask(Order order, OrderProcessor processor, int maxRetries) {
        this.order = order;
        this.processor = processor;
        this.maxRetries = maxRetries;
    }

    /**
     * Attempts to process the order.
     * Returns true immediately on success.
     * Retries up to maxRetries times on failure.
     * Returns false if every attempt fails.
     *
     * @return true if the order was processed successfully, false otherwise
     */
    @Override
    public Boolean call() {
        for (int i = 0; i <= maxRetries; i++) {
            boolean process = processor.process(order);

            if (process) {
                return true;
            }
        }
        return false;
    }
}
