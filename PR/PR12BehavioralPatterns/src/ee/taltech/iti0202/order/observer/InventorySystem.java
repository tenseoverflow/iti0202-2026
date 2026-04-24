package ee.taltech.iti0202.order.observer;

import ee.taltech.iti0202.cart.Item;
import ee.taltech.iti0202.order.Order;
import ee.taltech.iti0202.order.OrderStatus;

import java.util.HashMap;
import java.util.Map;

/**
 * Observer that updates inventory levels based on order status changes.
 */
public class InventorySystem implements OrderObserver {
    // Simulate inventory (product name -> quantity in stock)
    private final Map<String, Integer> inventory;

    private static final int INITIAL_LAPTOP_STOCK = 50;
    private static final int INITIAL_MOUSE_STOCK = 200;
    private static final int INITIAL_KEYBOARD_STOCK = 150;
    private static final int INITIAL_MONITOR_STOCK = 75;
    private static final int INITIAL_WEBCAM_STOCK = 100;
    private static final int INITIAL_HEADPHONES_STOCK = 180;
    private static final int DEFAULT_STOCK = 0;

    /**
     * Creates a new inventory system with initial stock.
     */
    public InventorySystem() {
        this.inventory = new HashMap<>();
        initializeTestInventory();
    }

    /**
     * Initializes the inventory with test data.
     */
    private void initializeTestInventory() {
        inventory.put("Laptop", INITIAL_LAPTOP_STOCK);
        inventory.put("Mouse", INITIAL_MOUSE_STOCK);
        inventory.put("Keyboard", INITIAL_KEYBOARD_STOCK);
        inventory.put("Monitor", INITIAL_MONITOR_STOCK);
        inventory.put("Webcam", INITIAL_WEBCAM_STOCK);
        inventory.put("Headphones", INITIAL_HEADPHONES_STOCK);
    }

    /**
     * Called when order status changes. Reserves items when order is confirmed,
     * restores items when order is cancelled.
     *
     * @param order     Order whose status changed
     * @param oldStatus Previous status
     * @param newStatus New status
     */
    @Override
    public void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        if (newStatus.equals(OrderStatus.CONFIRMED)) {
            reserveItems(order);
        }

        if (oldStatus.equals(OrderStatus.CONFIRMED) && newStatus.equals(OrderStatus.CANCELLED)) {
            restoreItems(order);
        }
    }

    /**
     * Reserves order items from inventory.
     *
     * @param order Order whose items should be reserved
     */
    private void reserveItems(Order order) {
        System.out.println("[INVENTORY] Updating for order #" + order.getOrderId());

        for (Item item : order.getItems()) {
            String productName = item.name();
            int quantity = item.quantity();

            Integer currentStock = inventory.getOrDefault(productName, DEFAULT_STOCK);
            int newStock = Math.max(DEFAULT_STOCK, currentStock - quantity);
            inventory.put(productName, newStock);

            System.out.println(productName + ": " + currentStock + " -> " + newStock + " (-" + quantity + ")");
        }

        System.out.println();
    }

    /**
     * Restores order items to inventory (in case of cancellation).
     *
     * @param order Order whose items should be restored
     */
    private void restoreItems(Order order) {
        System.out.println("[INVENTORY] Restoring items for order #" + order.getOrderId());

        for (Item item : order.getItems()) {
            String productName = item.name();
            int quantity = item.quantity();

            Integer currentStock = inventory.getOrDefault(productName, DEFAULT_STOCK);
            int newStock = currentStock + quantity;
            inventory.put(productName, newStock);

            System.out.println(productName + ": " + currentStock + " -> " + newStock + " (+" + quantity + ")");
        }

        System.out.println();
    }

    /**
     * Returns stock level for a product.
     *
     * @param productName Name of the product
     * @return Current stock level (0 if product not found)
     */
    public int getStock(String productName) {
        return inventory.getOrDefault(productName, DEFAULT_STOCK);
    }

    /**
     * Returns entire inventory information.
     *
     * @return Copy of the inventory map
     */
    public Map<String, Integer> getInventory() {
        return new HashMap<>(inventory);
    }
}
