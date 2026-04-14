package ee.taltech.iti0202.sealed.payment;

import java.math.BigDecimal;

/**
 * Represents a credit card payment.
 *
 * <p>cardNumber: 16-digit card number<br>
 * cardHolder: name on the card<br>
 * expiryDate: expiry in MM/YY format<br>
 * cvv: 3-digit security code<br>
 * amount: payment amount</p>
 */
public record CreditCardPayment(
        String cardNumber,
        String cardHolder,
        String expiryDate,
        int cvv,
        BigDecimal amount) implements Payment {
}
