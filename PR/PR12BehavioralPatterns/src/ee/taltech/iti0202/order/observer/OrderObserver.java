package ee.taltech.iti0202.order.observer;

import ee.taltech.iti0202.order.Order;
import ee.taltech.iti0202.order.OrderStatus;

/**
 * Observer interface for tracking order status changes
 */
public interface OrderObserver {
    /**
     * Called when the order status changes
     *
     * @param order Order whose status changed
     * @param oldStatus Previous status
     * @param newStatus New status
     */
    void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus);
}
