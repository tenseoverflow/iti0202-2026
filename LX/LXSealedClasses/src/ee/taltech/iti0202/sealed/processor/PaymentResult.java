package ee.taltech.iti0202.sealed.processor;

import ee.taltech.iti0202.sealed.payment.Payment;

import java.math.BigDecimal;

/**
 * Sealed interface representing the result of a payment processing attempt.
 *
 * <p>This is an example of a nested sealed hierarchy — PaymentResult itself is sealed,
 * and its two permitted subtypes are defined as inner records in the same file.
 * This pattern is common in real-world Java code for modeling outcomes that have
 * distinct success and failure cases.</p>
 *
 * <p>Callers handling a PaymentResult can use a switch expression and the compiler
 * will ensure both Success and Failure are handled.</p>
 */
public sealed interface PaymentResult permits PaymentResult.Success, PaymentResult.Failure {

    /**
     * Returns the original payment that was processed.
     *
     * @return the payment
     */
    Payment payment();

    /** Represents a successfully processed payment with the applied fee and total charged amount. */
    record Success(Payment payment, BigDecimal fee, BigDecimal total) implements PaymentResult { }

    /** Represents a failed payment attempt with the reason for the failure. */
    record Failure(Payment payment, String reason) implements PaymentResult { }
}
