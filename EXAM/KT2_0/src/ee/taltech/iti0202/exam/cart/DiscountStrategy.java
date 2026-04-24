package ee.taltech.iti0202.exam.cart;

import java.util.List;

/**
 * Strategy for computing the final price of a cart based on the subtotal
 * and the concrete list of items.
 */
public interface DiscountStrategy {

    /**
     * Applies the discount and returns the new total.
     *
     * @param subtotal the raw sum of price * quantity across all items
     * @param items    the items in the cart (read-only snapshot)
     * @return the discounted total
     */
    double applyDiscount(double subtotal, List<CartItem> items);
}
