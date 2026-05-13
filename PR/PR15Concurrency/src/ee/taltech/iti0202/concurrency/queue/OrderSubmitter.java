package ee.taltech.iti0202.concurrency.queue;

import ee.taltech.iti0202.concurrency.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderSubmitter implements Runnable {

    private final OrderBuffer buffer;
    private final List<Order> orders;

    /**
     * Creates an OrderSubmitter for the given buffer and order list.
     *
     * @param buffer the buffer to submit orders into
     * @param orders the orders to submit
     */
    public OrderSubmitter(OrderBuffer buffer, List<Order> orders) {
        this.buffer = buffer;
        this.orders = orders;
    }

    /**
     * Wraps each order as a {@link BufferItem.OrderItem} and submits it to the
     * buffer in sequence, then sends a {@link BufferItem.Stop} poison pill to
     * signal completion. Stops cleanly if interrupted.
     */
    @Override
    public void run() {
        List<BufferItem.OrderItem> temp = new ArrayList<>();

        for (var ity : orders) {
            try {
                buffer.submit(new BufferItem.OrderItem(ity));
            } catch (InterruptedException e) {
                return;
            }
        }

        try {
            buffer.submit(new BufferItem.Stop());
        } catch (InterruptedException ignored) {
        }
    }
}
