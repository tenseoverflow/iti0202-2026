package ee.taltech.iti0202.exam.cart;

/**
 * Observer for shopping-cart events.
 */
public interface CartListener {

    /**
     * Called after an item is added to the cart.
     *
     * @param item the added item
     */
    void onItemAdded(CartItem item);

    /**
     * Called after an item is removed from the cart.
     *
     * @param item the removed item
     */
    void onItemRemoved(CartItem item);

    /**
     * Called after the cart is checked out.
     *
     * @param finalTotal the discounted total returned by the strategy
     */
    void onCheckout(double finalTotal);
}
