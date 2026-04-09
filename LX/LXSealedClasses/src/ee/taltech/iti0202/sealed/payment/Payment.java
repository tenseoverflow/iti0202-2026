package ee.taltech.iti0202.sealed.payment;

import java.math.BigDecimal;

/**
 * Sealed interface representing a payment.
 * Only three payment types are permitted: CreditCardPayment, BankTransferPayment, CryptoPayment.
 *
 * <p>Using a sealed interface ensures that all payment types are known at compile time,
 * which allows the compiler to verify exhaustive handling in switch expressions.</p>
 */
public interface Payment {

    /**
     * Returns the payment amount.
     *
     * @return payment amount
     */
    BigDecimal amount();
}
