package ee.taltech.iti0202.cart;

/**
 * Represents an item in a shopping cart.
 *
 * @param name Name of the item
 * @param price Price per unit in EUR
 * @param quantity Number of units
 */
public record Item(String name, double price, int quantity) {

    /**
     * Calculates the total price of the item.
     *
     * @return Total price (price × quantity)
     */
    public double getTotalPrice() {
        return price * quantity;
    }

    /**
     * Returns a string representation of the item.
     *
     * @return Formatted string with name, price, quantity, and total
     */
    @Override
    public String toString() {
        return String.format("%s (%.2f€ x %d = %.2f€)", name, price, quantity, getTotalPrice());
    }
}
