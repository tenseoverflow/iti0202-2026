package ee.taltech.iti0202.exam.cart;

/**
 * Single line item in a shopping cart.
 *
 * @param name     item name
 * @param price    unit price
 * @param quantity how many units
 */
public record CartItem(String name, double price, int quantity) {
}
