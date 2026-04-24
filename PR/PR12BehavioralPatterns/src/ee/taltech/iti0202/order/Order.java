package ee.taltech.iti0202.order;

import ee.taltech.iti0202.cart.Item;
import ee.taltech.iti0202.order.observer.OrderObserver;
import ee.taltech.iti0202.payment.PaymentResult;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Order created after successful payment processing.
 * Implements the Observer pattern to notify observers of status changes.
 */
public class Order {
    private static final int ORDER_ID_LENGTH = 8;

    private final String orderId;
    private final List<Item> items;
    private final PaymentResult paymentResult;
    private final LocalDateTime createdAt;
    private final List<OrderObserver> observers;
    private OrderStatus status;

    /**
     * Creates a new order
     *
     * @param items         Order items
     * @param paymentResult Payment result object
     */
    public Order(List<Item> items, PaymentResult paymentResult) {
        if (paymentResult == null || !paymentResult.success()) {
            throw new IllegalArgumentException("Payment must be successful");
        }
        this.orderId = UUID.randomUUID().toString().substring(0, ORDER_ID_LENGTH).toUpperCase();
        this.items = new ArrayList<>(items);
        this.paymentResult = paymentResult;
        this.createdAt = LocalDateTime.now();
        this.observers = new ArrayList<>();
        this.status = OrderStatus.PLACED;
    }

    /**
     * Registers a new observer
     *
     * @param observer Observer who wants to be notified of order changes
     */
    public void addObserver(OrderObserver observer) {
        if (observer == null) {
            return;
        }

        if (observers.contains(observer)) {
            return;
        }

        this.observers.add(observer);
    }

    /**
     * Removes an observer.
     *
     * @param observer Observer who no longer wants notifications
     */
    public void removeObserver(OrderObserver observer) {
        this.observers.remove(observer);
    }

    /**
     * Notifies all observers about order status change.
     *
     * @param oldStatus Previous status
     * @param newStatus New status
     */
    private void notifyObservers(OrderStatus oldStatus, OrderStatus newStatus) {
        for (var observer : observers) {
            observer.onOrderStatusChanged(this, oldStatus, newStatus);
        }
    }

    /**
     * Changes order status and notifies all observers.
     *
     * @param newStatus New status
     * @throws IllegalStateException If status transition is not allowed
     */
    public void setStatus(OrderStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        if (!isValidTransition(status, newStatus)) {
            throw new IllegalStateException(
                    "Cannot transition from " + status.getDescription() + " to " + newStatus.getDescription());
        }

        notifyObservers(status, newStatus);

        this.status = newStatus;
    }

    /**
     * Checks if status transition is valid.
     *
     * @param from Current status
     * @param to   Desired status
     * @return true if transition is allowed, false otherwise
     */
    private boolean isValidTransition(OrderStatus from, OrderStatus to) {
        // Allow staying in same state (no-op)
        if (from == to) {
            return true;
        }

        // CANCELLED is terminal - can't change from it
        if (from == OrderStatus.CANCELLED) {
            return false;
        }

        // DELIVERED is terminal - can't change from it
        if (from == OrderStatus.DELIVERED) {
            return false;
        }

        // Can cancel from any non-terminal state
        if (to == OrderStatus.CANCELLED) {
            return true;
        }

        // Normal progression: PLACED -> CONFIRMED -> SHIPPED -> DELIVERED
        return switch (from) {
            case PLACED -> to == OrderStatus.CONFIRMED;
            case CONFIRMED -> to == OrderStatus.SHIPPED;
            case SHIPPED -> to == OrderStatus.DELIVERED;
            default -> false;
        };
    }

    /**
     * Returns order ID.
     *
     * @return Unique order identifier
     */
    public String getOrderId() {
        return orderId;
    }

    /**
     * Returns order items.
     *
     * @return Unmodifiable list of items
     */
    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    /**
     * Returns payment result.
     *
     * @return Payment result object
     */
    public PaymentResult getPaymentResult() {
        return paymentResult;
    }

    /**
     * Returns order creation time.
     *
     * @return DateTime when order was created
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * Returns current status.
     *
     * @return Current order status
     */
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Returns order total.
     *
     * @return Total price of all items in EUR
     */
    public double getTotal() {
        return items.stream().mapToDouble(Item::getTotalPrice).sum();
    }

    /**
     * Returns total item count.
     *
     * @return Total quantity of all items
     */
    public int getItemCount() {
        return items.stream().mapToInt(Item::quantity).sum();
    }

    /**
     * Returns number of registered observers.
     *
     * @return Number of observers
     */
    public int getObserverCount() {
        return observers.size();
    }

    /**
     * Returns a string representation of the order.
     *
     * @return Formatted order details
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        StringBuilder sb = new StringBuilder();
        sb.append("Order #").append(orderId).append("\n");
        sb.append("Status: ").append(status.getDescription()).append("\n");
        sb.append("Created: ").append(createdAt.format(formatter)).append("\n");
        sb.append("Total: ").append(String.format("%.2f", getTotal())).append("€\n");
        sb.append("Items: ").append(getItemCount()).append("\n");
        sb.append("Products:\n");
        for (Item item : items) {
            sb.append("  ").append(item.toString()).append("\n");
        }
        sb.append("Payment: ").append(paymentResult.message()).append("\n");
        if (paymentResult.getTransactionId().isPresent()) {
            sb.append("Transaction: ").append(paymentResult.getTransactionId().get()).append("\n");
        }
        sb.append("Observers: ").append(observers.size()).append("\n");
        return sb.toString();
    }
}
