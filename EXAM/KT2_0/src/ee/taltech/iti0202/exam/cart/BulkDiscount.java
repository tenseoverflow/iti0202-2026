package ee.taltech.iti0202.exam.cart;

import java.util.List;

/**
 * Per-item bulk discount: items whose own quantity meets or exceeds
 * {@code minQty} get the percent taken off their line total; other
 * items are billed at full price.
 */
public class BulkDiscount implements DiscountStrategy {

    /**
     * @param minQty  threshold quantity per item
     * @param percent percent to take off each qualifying line, e.g. 20.0 = 20% off
     */
    public BulkDiscount(int minQty, double percent) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public double applyDiscount(double subtotal, List<CartItem> items) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
