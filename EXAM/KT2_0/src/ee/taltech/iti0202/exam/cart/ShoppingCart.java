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

    private DiscountStrategy strat;
    private List<CartItem> cart = new ArrayList<>();
    private List<CartListener> listeners = new ArrayList<>();

    /**
     * @param strategy the initial discount strategy
     */
    public ShoppingCart(DiscountStrategy strategy) {
        this.strat = strategy;
    }

    /**
     * Adds an item to the cart and notifies listeners. {@code null} is ignored.
     *
     * @param item item to add
     */
    public void addItem(CartItem item) {
        if (item == null) {
            return;
        }

        cart.add(item);
        for (var listener : listeners) {
            listener.onItemAdded(item);
        }
    }

    /**
     * Removes the first item with the given name and notifies listeners.
     *
     * @param name item name to remove
     * @return true if an item was removed, false otherwise
     */
    public boolean removeItem(String name) {
        for (var item : cart) {
            if (item.name().equals(name)) {
                cart.remove(item);

                for (var listener : listeners) {
                    listener.onItemRemoved(item);
                }

                return true;
            }
        }
        return false;
    }

    /**
     * @return a copy of the current cart contents
     */
    public List<CartItem> getItems() {
        return cart;
    }

    /**
     * @return number of items currently in the cart
     */
    public int size() {
        return cart.size();
    }

    /**
     * Swaps in a new discount strategy at runtime.
     *
     * @param strategy the new strategy
     */
    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.strat = strategy;
    }

    /**
     * @return the currently active discount strategy
     */
    public DiscountStrategy getDiscountStrategy() {
        return strat;
    }

    /**
     * Subscribes a listener to cart events. {@code null} is ignored.
     *
     * @param listener listener to subscribe
     */
    public void addListener(CartListener listener) {
        if (listener == null) {
            return;
        }

        listeners.add(listener);
    }

    /**
     * Unsubscribes a listener.
     *
     * @param listener listener to remove
     * @return true if the listener was subscribed
     */
    public boolean removeListener(CartListener listener) {
        if (listeners.contains(listener)) {

            listeners.remove(listener);
            return true;
        }
        return false;

    }

    /**
     * @return the raw subtotal (sum of {@code price * quantity}), with no
     * discount applied
     */
    public double getSubtotal() {
        return cart.stream().map(cartItem -> cartItem.price() * cartItem.quantity()).reduce(0.0, Double::sum);
    }

    /**
     * Performs the checkout: computes the subtotal, asks the current strategy
     * for the discounted total, notifies all listeners with {@code onCheckout}
     * and empties the cart.
     *
     * @return the discounted total
     */
    public double checkout() {
        double theSum = strat.applyDiscount(getSubtotal(), cart);

        for (var listener : listeners) {
            listener.onCheckout(theSum);
        }

        cart.clear();

        return theSum;
    }
}
