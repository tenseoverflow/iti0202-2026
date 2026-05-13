package ee.taltech.iti0202.concurrency.queue;

import ee.taltech.iti0202.concurrency.Order;

/**
 * Sum type carried by {@link OrderBuffer}. Either a real order to handle
 * ({@link OrderItem}) or a typed poison pill that tells the consumer to stop
 * ({@link Stop}). Using a sealed type instead of a string sentinel means the
 * compiler can verify exhaustive handling and a real order with any
 * {@code orderId} cannot be mistaken for the stop signal.
 */
public sealed interface BufferItem permits BufferItem.OrderItem, BufferItem.Stop {

    /**
     * Buffer item carrying a real {@link Order}.
     *
     * @param order the wrapped order
     */
    record OrderItem(Order order) implements BufferItem { }

    /**
     * Poison pill. When a consumer takes one of these, it stops.
     */
    record Stop() implements BufferItem { }
    
}
