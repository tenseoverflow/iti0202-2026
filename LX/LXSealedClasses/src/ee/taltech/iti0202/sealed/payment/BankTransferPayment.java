package ee.taltech.iti0202.sealed.payment;

import java.math.BigDecimal;

/**
 * Represents a bank transfer payment.
 *
 * <p>iban: recipient IBAN (15-34 characters)<br>
 * recipientName: name of the recipient<br>
 * reference: payment reference number<br>
 * amount: payment amount</p>
 */
public record BankTransferPayment(
        String iban,
        String recipientName,
        String reference,
        BigDecimal amount) implements Payment {
}
