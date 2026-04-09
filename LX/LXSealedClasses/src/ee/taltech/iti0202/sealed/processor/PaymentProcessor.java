package ee.taltech.iti0202.sealed.processor;

import ee.taltech.iti0202.sealed.fee.FeeCalculator;
import ee.taltech.iti0202.sealed.payment.Payment;
import ee.taltech.iti0202.sealed.validator.PaymentValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Orchestrates payment validation, fee calculation, and processing.
 *
 * <p>Each call to process() runs the payment through a validator and, if valid,
 * through fee calculation. The result is a sealed PaymentResult — either a Success
 * with the calculated fee and total, or a Failure with the reason.</p>
 */
public class PaymentProcessor {

    private final PaymentValidator validator = new PaymentValidator();
    private final FeeCalculator feeCalculator = new FeeCalculator();
    private final List<Payment> processedPayments = new ArrayList<>();

    /**
     * Processes the given payment.
     *
     * <p>If the payment passes validation, calculates the fee and total (amount + fee),
     * adds the payment to the processed list, and returns a PaymentResult.Success.
     * If the payment fails validation, returns a PaymentResult.Failure.</p>
     *
     * @param payment the payment to process
     * @return the result of the processing attempt
     */
    public PaymentResult process(Payment payment) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Returns an unmodifiable list of all successfully processed payments in the order they were processed.
     *
     * @return list of processed payments
     */
    public List<Payment> getProcessedPayments() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
