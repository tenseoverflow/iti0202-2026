package ee.taltech.iti0202.stock.exceptions;

/**
 * Special exception for product registering.
 * <p>
 * You MUST NOT change anything here!
 * Use this exception in your implementation.
 */
public class ProductRegistrationException extends RuntimeException {
    public ProductRegistrationException(String message, Throwable cause) {
        super(message, cause);
    }
}
