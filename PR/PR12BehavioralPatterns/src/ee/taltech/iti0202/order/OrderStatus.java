package ee.taltech.iti0202.order;

/**
 * Order status enumeration representing the various states an order can be in.
 */
public enum OrderStatus {
    /** Order has been placed but not yet confirmed */
    PLACED("Order placed"),
    /** Order has been confirmed and is ready for shipment */
    CONFIRMED("Order confirmed"),
    /** Order has been shipped to customer */
    SHIPPED("Order shipped"),
    /** Order has been delivered to customer */
    DELIVERED("Order delivered"),
    /** Order has been cancelled */
    CANCELLED("Order cancelled");

    private final String description;

    /**
     * Creates an order status with a description.
     *
     * @param description Human-readable description of the status
     */
    OrderStatus(String description) {
        this.description = description;
    }

    /**
     * Returns the description of this order status.
     *
     * @return Human-readable description
     */
    public String getDescription() {
        return description;
    }
}
