package ee.taltech.iti0202.concurrency;

/**
 * Represents a customer order in the fulfillment center.
 *
 * @param orderId  unique identifier for the order
 * @param item     the name of the item ordered
 * @param quantity the number of units ordered
 */
public record Order(String orderId, String item, int quantity) {
}
