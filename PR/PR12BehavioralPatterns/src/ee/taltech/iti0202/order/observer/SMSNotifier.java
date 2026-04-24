package ee.taltech.iti0202.order.observer;

import ee.taltech.iti0202.order.Order;
import ee.taltech.iti0202.order.OrderStatus;

/**
 * Observer that sends SMS notifications to customers about order status changes.
 */
public class SMSNotifier implements OrderObserver {
    private final String phoneNumber;

    /**
     * Creates a new SMS notifier.
     *
     * @param phoneNumber Phone number to send SMS notifications to
     */
    public SMSNotifier(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Called when order status changes. Sends an SMS notification to the customer.
     *
     * @param order Order whose status changed
     * @param oldStatus Previous status
     * @param newStatus New status
     */
    @Override
    public void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Generates SMS message based on order status.
     *
     * @param order Order object
     * @param status New order status
     * @return SMS message text
     */
    private String getSMSMessage(Order order, OrderStatus status) {
        return switch (status) {
            case PLACED -> String.format("Order #%s placed. Total: %.2f€", order.getOrderId(), order.getTotal());
            case CONFIRMED -> String.format("Order #%s confirmed!", order.getOrderId());
            case SHIPPED -> String.format("Order #%s shipped! Arrives in 2-3 days.", order.getOrderId());
            case DELIVERED -> String.format("Order #%s delivered!", order.getOrderId());
            case CANCELLED -> String.format("Order #%s cancelled. Refund processing.", order.getOrderId());
        };
    }

    /**
     * Returns the phone number for this notifier.
     *
     * @return Phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }
}
