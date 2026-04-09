package ee.taltech.iti0202.sealed.validator;

import ee.taltech.iti0202.sealed.payment.Payment;

import java.util.List;

/**
 * Validates payments according to type-specific business rules.
 *
 * <p>Because Payment is a sealed interface, the switch expression in validate()
 * is exhaustive — the compiler guarantees all permitted types are handled
 * and no default branch is needed.</p>
 */
public class PaymentValidator {

    private static final int CARD_NUMBER_LENGTH = 16;
    private static final int MIN_CVV = 100;
    private static final int MAX_CVV = 999;
    private static final int MIN_IBAN_LENGTH = 15;
    private static final int MAX_IBAN_LENGTH = 34;
    private static final List<String> SUPPORTED_CURRENCIES = List.of("BTC", "ETH", "USDT");

    /**
     * Validates the given payment based on its type.
     *
     * <p>Validation rules per type:
     * <ul>
     *   <li>
     *      CreditCard: no field may be null; 16-digit card number; non-blank holder; 
     *      MM/YY expiry; CVV between 100–999; positive amount
     *   </li>
     *   <li>BankTransfer: IBAN length 15–34; non-blank recipient; positive amount</li>
     *   <li>Crypto: non-blank wallet address; supported currency (BTC/ETH/USDT); positive amount</li>
     * </ul>
     *
     * @param payment the payment to validate
     * @return true if the payment passes all rules, false otherwise
     */
    public boolean validate(Payment payment) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

}
