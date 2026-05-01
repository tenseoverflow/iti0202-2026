package ee.taltech.iti0202.exam.cart;

/**
 * Cart listener that keeps running statistics: how many units have been
 * added / removed, how many checkouts happened, and the total revenue.
 */
public class StatisticsListener implements CartListener {

    int getItem = 0;
    int getRemoved = 0;
    int checkout = 0;
    double totalRev = 0;

    @Override
    public void onItemAdded(CartItem item) {
        getItem += item.quantity();
    }

    @Override
    public void onItemRemoved(CartItem item) {
        getRemoved += item.quantity();
    }

    @Override
    public void onCheckout(double finalTotal) {
        checkout += 1;
        totalRev += finalTotal;
    }

    /**
     * @return total number of units added across all {@code onItemAdded} calls
     */
    public int getItemsAdded() {
        return getItem;
    }

    /**
     * @return total number of units removed across all {@code onItemRemoved} calls
     */
    public int getItemsRemoved() {
        return getRemoved;
    }

    /**
     * @return how many checkouts have been observed
     */
    public int getCheckoutCount() {
        return checkout;
    }

    /**
     * @return sum of all checkout totals observed
     */
    public double getTotalRevenue() {
        return totalRev;
    }
}
