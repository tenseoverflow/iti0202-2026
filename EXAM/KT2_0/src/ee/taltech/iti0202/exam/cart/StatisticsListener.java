package ee.taltech.iti0202.exam.cart;

/**
 * Cart listener that keeps running statistics: how many units have been
 * added / removed, how many checkouts happened, and the total revenue.
 */
public class StatisticsListener implements CartListener {

    @Override
    public void onItemAdded(CartItem item) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void onItemRemoved(CartItem item) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void onCheckout(double finalTotal) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * @return total number of units added across all {@code onItemAdded} calls
     */
    public int getItemsAdded() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * @return total number of units removed across all {@code onItemRemoved} calls
     */
    public int getItemsRemoved() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * @return how many checkouts have been observed
     */
    public int getCheckoutCount() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * @return sum of all checkout totals observed
     */
    public double getTotalRevenue() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
