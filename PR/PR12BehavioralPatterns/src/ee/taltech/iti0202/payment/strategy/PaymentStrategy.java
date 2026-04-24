package ee.taltech.iti0202.payment.strategy;

import ee.taltech.iti0202.payment.PaymentResult;

/**
 * Strategy interface for payment processing
 *
 * Different payment methods (Credit card, paypal etc.) can implement this interface
 * to decouple payment logic from shopping cart logic.
 */
public interface PaymentStrategy {

    /**
     * Processes the payment for given amount of money
     *
     * @param amount amount to be paid in EUR
     * @return PaymentResult payment result object
     */
    PaymentResult processPayment(double amount);

    /**
     * Returns the name of payment method
     *
     * @return Name of the payment method
     */
    String getPaymentMethodName();
}
