package ee.taltech.iti0202.payment;

import java.util.Optional;

/**
 * Represents the result of a payment transaction.
 *
 * @param success Whether the payment was successful
 * @param message Message describing the payment result
 * @param transactionId Unique transaction identifier (null if payment failed)
 */
public record PaymentResult(boolean success, String message, String transactionId) {

    /**
     * Creates a payment result object without a transaction id.
     * Meant to be used when a payment failed.
     *
     * @param success Whether the payment was successful
     * @param message Message describing the payment result
     */
    public PaymentResult(boolean success, String message) {
        this(success, message, null);
    }

    /**
     * Returns the transaction id.
     *
     * @return Transaction id wrapped in Optional (empty if not available)
     */
    public Optional<String> getTransactionId() {
        return Optional.ofNullable(transactionId);
    }

    /**
     * Returns a string representation of the payment result.
     *
     * @return Formatted payment result with success indicator and message
     */
    @Override
    public String toString() {
        if (success) {
            return String.format("✓ %s [ID: %s]", message, transactionId != null ? transactionId : "N/A");
        } else {
            return String.format("✗ %s", message);
        }
    }
}
