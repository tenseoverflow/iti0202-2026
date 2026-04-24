package ee.taltech.iti0202.exam.cart;

import java.util.ArrayList;
import java.util.List;

/**
 * Context class that ties together the Strategy (discount) and Observer
 * (listeners) patterns. Holds the items, the current discount strategy and
 * any subscribed listeners, and exposes a {@link #checkout()} operation
 * that applies the strategy and notifies every listener.
 */
public class ShoppingCart {

    /**
     * @param strategy the initial discount strategy
     */
    public ShoppingCart(DiscountStrategy strategy) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Adds an item to the cart and notifies listeners. {@code null} is ignored.
     *
     * @param item item to add
     */
    public void addItem(CartItem item) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Removes the first item with the given name and notifies listeners.
     *
     * @param name item name to remove
     * @return true if an item was removed, false otherwise
     */
    public boolean removeItem(String name) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * @return a copy of the current cart contents
     */
    public List<CartItem> getItems() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * @return number of items currently in the cart
     */
    public int size() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Swaps in a new discount strategy at runtime.
     *
     * @param strategy the new strategy
     */
    public void setDiscountStrategy(DiscountStrategy strategy) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * @return the currently active discount strategy
     */
    public DiscountStrategy getDiscountStrategy() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Subscribes a listener to cart events. {@code null} is ignored.
     *
     * @param listener listener to subscribe
     */
    public void addListener(CartListener listener) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Unsubscribes a listener.
     *
     * @param listener listener to remove
     * @return true if the listener was subscribed
     */
    public boolean removeListener(CartListener listener) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * @return the raw subtotal (sum of {@code price * quantity}), with no
     *         discount applied
     */
    public double getSubtotal() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Performs the checkout: computes the subtotal, asks the current strategy
     * for the discounted total, notifies all listeners with {@code onCheckout}
     * and empties the cart.
     *
     * @return the discounted total
     */
    public double checkout() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
