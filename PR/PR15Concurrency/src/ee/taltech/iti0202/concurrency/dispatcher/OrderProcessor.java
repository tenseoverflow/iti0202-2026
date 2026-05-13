package ee.taltech.iti0202.concurrency.dispatcher;

import ee.taltech.iti0202.concurrency.Order;

@FunctionalInterface
public interface OrderProcessor {

    /**
     * Processes the given order.
     *
     * @param order the order to process
     * @return true if processing succeeded, false otherwise
     */
    boolean process(Order order);
}
