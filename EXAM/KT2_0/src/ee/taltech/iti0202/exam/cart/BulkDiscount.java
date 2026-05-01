package ee.taltech.iti0202.exam.cart;

import java.util.List;

/**
 * Per-item bulk discount: items whose own quantity meets or exceeds
 * {@code minQty} get the percent taken off their line total; other
 * items are billed at full price.
 */
public class BulkDiscount implements DiscountStrategy {

    private final int minQty;
    private final double percent;

    /**
     * @param minQty  threshold quantity per item
     * @param percent percent to take off each qualifying line, e.g. 20.0 = 20% off
     */
    public BulkDiscount(int minQty, double percent) {
        this.minQty = minQty;
        this.percent = percent / 100;
    }

    @Override
    public double applyDiscount(double subtotal, List<CartItem> items) {
        double pricey = 0;
        for (var item : items) {
            if (item.quantity() >= minQty) {
                pricey += item.quantity() * (item.price() * (1 - percent));
            } else {
                pricey += item.quantity() * item.price();
            }
        }
        return pricey;
    }
}
