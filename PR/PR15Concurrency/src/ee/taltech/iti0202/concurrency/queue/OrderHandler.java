package ee.taltech.iti0202.concurrency.queue;

import ee.taltech.iti0202.concurrency.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderHandler implements Runnable {

    private final OrderBuffer buffer;
    private final List<Order> handledOrders = new ArrayList<>();

    /**
     * Creates an OrderHandler that reads from the given buffer.
     *
     * @param buffer the buffer to consume from
     */
    public OrderHandler(OrderBuffer buffer) {
        this.buffer = buffer;
    }

    /**
     * Takes items from the buffer and pattern-matches each one: real orders are
     * appended to {@link #handledOrders}, a {@link BufferItem.Stop} ends the loop.
     * Stops cleanly if interrupted.
     */
    @Override
    public void run() {
        try {
            while (true) {
                BufferItem item = buffer.take();
                if (item.equals(new BufferItem.Stop())) {
                    break;
                } else {
                    BufferItem.OrderItem item1 = (BufferItem.OrderItem) item;
                    handledOrders.add(item1.order());
                }
            }
        } catch (InterruptedException ignored) {
        }
    }

    /**
     * Returns the list of orders handled so far (excludes the poison pill).
     *
     * @return handled orders
     */
    public List<Order> getHandledOrders() {
        return handledOrders;
    }
}
