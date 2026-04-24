package ee.taltech.iti0202.order.observer;

import ee.taltech.iti0202.order.Order;
import ee.taltech.iti0202.order.OrderStatus;

/**
 * Observer that sends email notifications to customers about order status changes.
 */
public class EmailNotifier implements OrderObserver {
    private final String customerEmail;

    /**
     * Creates a new email notifier.
     *
     * @param customerEmail Email address to send notifications to
     */
    public EmailNotifier(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    /**
     * Called when order status changes. Sends an email notification to the customer.
     *
     * @param order Order whose status changed
     * @param oldStatus Previous status
     * @param newStatus New status
     */
    @Override
    public void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        String subject = getEmailSubject(newStatus);
        String body = getEmailBody(order, newStatus);

        // Simulate sending email
        System.out.println("[EMAIL]");
        System.out.println("To: " + customerEmail);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
        System.out.println();
    }

    /**
     * Generates email subject based on order status.
     *
     * @param status Order status
     * @return Email subject line
     */
    private String getEmailSubject(OrderStatus status) {
        return switch (status) {
            case PLACED -> "Order Placed Successfully";
            case CONFIRMED -> "Order Confirmed";
            case SHIPPED -> "Your Order is on the Way!";
            case DELIVERED -> "Order Delivered";
            case CANCELLED -> "Order Cancelled";
        };
    }

    /**
     * Generates email body based on order status.
     *
     * @param order Order object
     * @param status Order status
     * @return Email body text
     */
    private String getEmailBody(Order order, OrderStatus status) {
        return switch (status) {
            case PLACED -> String.format(
                    "Hello!\n\nYour order #%s has been placed successfully." + "\nOrder total: %.2f€\n"
                            + "\nThank you for shopping with us!",
                    order.getOrderId(), order.getTotal()
            );
            case CONFIRMED -> String.format(
                    "Hello!\n\nYour order #%s has been confirmed and is ready to ship.\n"
                            + "\nTrack your order status in your account.",
                    order.getOrderId()
            );
            case SHIPPED -> String.format(
                    "Hello!\n\nYour order #%s has been shipped!\n\nEstimated delivery: 2-3 business days.",
                    order.getOrderId()
            );
            case DELIVERED -> String.format(
                    "Hello!\n\nYour order #%s has been delivered!\n\nWe hope you enjoy your purchase!",
                    order.getOrderId()
            );
            case CANCELLED -> String.format(
                    "Hello!\n\nYour order #%s has been cancelled.\n"
                            + "\nRefund will be processed within 3-5 business days.",
                    order.getOrderId()
            );
        };
    }

    /**
     * Returns the customer email address.
     *
     * @return Customer email address
     */
    public String getCustomerEmail() {
        return customerEmail;
    }
}
