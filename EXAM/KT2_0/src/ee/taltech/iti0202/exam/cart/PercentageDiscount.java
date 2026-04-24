package ee.taltech.iti0202.exam.cart;

import java.util.List;

/**
 * Simple percent-off-the-whole-subtotal discount.
 */
public class PercentageDiscount implements DiscountStrategy {

    /**
     * @param percent percent to take off, e.g. 10.0 = 10% off
     */
    public PercentageDiscount(double percent) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public double applyDiscount(double subtotal, List<CartItem> items) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
