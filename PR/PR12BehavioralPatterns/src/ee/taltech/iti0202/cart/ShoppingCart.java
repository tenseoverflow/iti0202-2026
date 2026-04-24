package ee.taltech.iti0202.cart;

import ee.taltech.iti0202.order.Order;
import ee.taltech.iti0202.payment.PaymentResult;
import ee.taltech.iti0202.payment.strategy.PaymentStrategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Shopping cart that holds items and manages payment processing using the Strategy pattern.
 */
public class ShoppingCart {
    private final List<Item> items;
    private PaymentStrategy paymentStrategy;

    /**
     * Creates a new empty shopping cart.
     */
    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    /**
     * Completes checkout and processes payment based on strategy provided
     *
     * @return PaymentResult Payment result object
     * @throws IllegalStateException No strategy set or cart is empty
     */
    public PaymentResult checkout() {
        if (items.isEmpty()) {
            throw new IllegalStateException("Cannot checkout with empty cart");
        }

        if (paymentStrategy == null) {
            throw new IllegalStateException("Payment strategy not set. Please select a payment method.");
        }

        return paymentStrategy.processPayment(this.getTotal());
    }

    /**
     * Sets the payment strategy for this cart
     *
     * @param paymentStrategy Strategy to be used
     */
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    /**
     * Returns the strategy currently in use.
     *
     * @return Current payment strategy or null if not set
     */
    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    /**
     * Add item to cart
     *
     * @param item Item to add
     */
    public void addItem(Item item) {
        if (item != null) {
            items.add(item);
        }
    }

    /**
     * Removes item from cart based on name.
     *
     * @param itemName Name of item to remove
     * @return true, if item was found, false otherwise
     */
    public boolean removeItem(String itemName) {
        return items.removeIf(item -> item.name().equals(itemName));
    }

    /**
     * Clears the shopping cart.
     */
    public void clear() {
        items.clear();
    }

    /**
     * Returns the amount of items in shopping cart.
     *
     * @return Total quantity of all items
     */
    public int getItemCount() {
        return items.stream().mapToInt(Item::quantity).sum();
    }

    /**
     * Calculates the sum price of the cart
     *
     * @return Sum total of all items
     */
    public double getTotal() {
        return items.stream().mapToDouble(Item::getTotalPrice).sum();
    }

    /**
     * Returns all items in cart.
     *
     * @return Unmodifiable list of items
     */
    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    /**
     * Processes checkout payment and creates an order from the cart contents.
     * On successful payment, the cart is cleared.
     *
     * @return Order created from cart items and payment result
     * @throws IllegalStateException if payment fails
     */
    public Order placeOrder() {
        PaymentResult yesh = this.checkout();

        if (!yesh.success()) {
            throw new IllegalStateException("Payment failed: " + yesh.message());
        }

        var ordery = new Order(items, yesh);

        this.clear();

        return ordery;
    }

    /**
     * Returns a string representation of the shopping cart.
     *
     * @return Formatted cart contents with total and payment method
     */
    @Override
    public String toString() {
        if (items.isEmpty()) {
            return "Shopping Cart: Empty";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Shopping Cart:\n");
        sb.append("====================\n");

        for (Item item : items) {
            sb.append(item.toString()).append("\n");
        }

        sb.append("====================\n");
        sb.append(String.format("Total: %.2f€ (%d items)\n", getTotal(), getItemCount()));

        if (paymentStrategy != null) {
            sb.append(String.format("Payment method: %s\n", paymentStrategy.getPaymentMethodName()));
        } else {
            sb.append("Payment method: Not selected\n");
        }

        return sb.toString();
    }
}
