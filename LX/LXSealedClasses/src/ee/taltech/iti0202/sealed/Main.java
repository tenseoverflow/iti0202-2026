package ee.taltech.iti0202.sealed;

import ee.taltech.iti0202.sealed.payment.BankTransferPayment;
import ee.taltech.iti0202.sealed.payment.CreditCardPayment;
import ee.taltech.iti0202.sealed.payment.CryptoPayment;
import ee.taltech.iti0202.sealed.payment.Payment;
import ee.taltech.iti0202.sealed.processor.PaymentProcessor;
import ee.taltech.iti0202.sealed.processor.PaymentResult;

import java.math.BigDecimal;
import java.util.List;

/**
 * Demonstrates the payment processing system.
 */
public class Main {

    public static void main(String[] args) {
        final PaymentProcessor processor = new PaymentProcessor();

        // Credit card — valid: 16-digit number, MM/YY expiry, 3-digit CVV, positive amount
        final Payment validCard = new CreditCardPayment(
                "4111111111111111", "Alice Smith", "12/26", 123, new BigDecimal("150.00"));

        // Credit card — invalid: card number too short, bad expiry, CVV below minimum
        final Payment invalidCard = new CreditCardPayment(
                "1234", "Bob Jones", "13/99", 99, new BigDecimal("50.00"));

        // Bank transfer — amount >= 1000, so the fee is waived
        final Payment largeTransfer = new BankTransferPayment(
                "EE382200221020145685", "Acme Corp", "INV-2024-001", new BigDecimal("2500.00"));

        // Bank transfer — amount below threshold, flat €0.50 fee applies
        final Payment smallTransfer = new BankTransferPayment(
                "EE382200221020145685", "Bob Jones", "REF-42", new BigDecimal("75.00"));

        // Crypto — valid BTC payment
        final Payment validCrypto = new CryptoPayment(
                "1A1zP1eP5QGefi2DMPTfTL5SLmv7Divf", "BTC", new BigDecimal("0.05"));

        // Crypto — invalid: DOGE is not a supported currency
        final Payment unsupportedCrypto = new CryptoPayment(
                "DH5yaieqoZN36fDVciNyRueRGvGLR3mr7L", "DOGE", new BigDecimal("500.00"));

        System.out.println("Processing payments...\n");

        for (Payment payment : List.of(
                validCard, invalidCard, largeTransfer, smallTransfer, validCrypto, unsupportedCrypto)) {
            final PaymentResult result = processor.process(payment);

            // PaymentResult is a sealed interface with exactly two permitted subtypes: Success and Failure.
            // The compiler can verify this switch is exhaustive — no default branch needed or wanted.
            // If a new result type is added to PaymentResult later, this switch will fail to compile
            // until the new case is handled. That is a feature, not a bug.
            final String line = switch (result) {
                case PaymentResult.Success s -> String.format(
                        "OK  | amount: %8s | fee: %5s | total: %8s | %s",
                        s.payment().amount(), s.fee(), s.total(), s.payment());
                case PaymentResult.Failure f -> String.format(
                        "ERR | %s | reason: %s",
                        f.payment(), f.reason());
            };

            System.out.println(line);
        }

        // Only the valid payments made it through
        System.out.println("\nSuccessfully processed: " + processor.getProcessedPayments().size() + " payment(s)");

        // Note: it is impossible to add a new Payment type from outside this module.
        // The compiler will reject any class that tries to implement Payment
        // unless it is listed in the permits clause. This gives the library author
        // full control over the set of valid payment types.
    }
}
