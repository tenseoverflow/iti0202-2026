package ee.taltech.iti0202.exam.cart;

/**
 * Manual sanity-check entry point for task 3.
 */
public final class Main {

    private static final int MAGIC = 20;

    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart(new PercentageDiscount(10));
        LoggingListener logger = new LoggingListener();
        StatisticsListener stats = new StatisticsListener();
        cart.addListener(logger);
        cart.addListener(stats);

        cart.addItem(new CartItem("apple", 1.0, 5));
        cart.addItem(new CartItem("bread", 3.0, 2));

        System.out.println("Subtotal: " + cart.getSubtotal()); // 11.0
        System.out.println("Final:    " + cart.checkout());    // 9.9

        System.out.println("Log: " + logger.getLog());
        System.out.println("Added units: " + stats.getItemsAdded());    // 7
        System.out.println("Revenue:     " + stats.getTotalRevenue()); // 9.9

        // Runtime strategy swap: per-item bulk discount (20% off items with qty >= 3)
        cart.setDiscountStrategy(new BulkDiscount(3, MAGIC));
        cart.addItem(new CartItem("bulk", 2.0, 5));  // 5*2=10, -20% = 8
        cart.addItem(new CartItem("small", 5.0, 1)); // 1*5=5, no discount
        System.out.println("Bulk checkout: " + cart.checkout()); // 13.0
    }
}
