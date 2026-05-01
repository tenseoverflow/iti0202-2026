package ee.taltech.iti0202.exam.cart;

import java.util.List;

/**
 * Simple percent-off-the-whole-subtotal discount.
 */
public class PercentageDiscount implements DiscountStrategy {
    private final double percent;

    /**
     * @param percent percent to take off, e.g. 10.0 = 10% off
     */
    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    @Override
    public double applyDiscount(double subtotal, List<CartItem> items) {
        return subtotal * (1 - percent / 100);
    }
}
