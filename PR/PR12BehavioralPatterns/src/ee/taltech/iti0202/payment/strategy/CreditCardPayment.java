package ee.taltech.iti0202.payment.strategy;

import ee.taltech.iti0202.payment.PaymentResult;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.UUID;

/**
 * Credit card payment strategy that processes payments through credit/debit cards.
 * Validates card number using Luhn algorithm, CVV, expiry date, and cardholder name.
 */
public class CreditCardPayment implements PaymentStrategy {
    private static final int MIN_CARD_LENGTH = 13;
    private static final int MAX_CARD_LENGTH = 19;
    private static final int MIN_NAME_LENGTH = 2;
    private static final int CARD_MASK_MIN_LENGTH = 4;
    private static final int CARD_MASK_LAST_DIGITS = 4;
    private static final int UUID_SUBSTRING_LENGTH = 8;
    private static final int LUHN_MAGIC_NUMBER = 9;
    private static final int LUHN_MOD = 10;

    private final String cardNumber;
    private final String cvv;
    private final String expiryDate; // Format: MM/YY
    private final String cardholderName;

    /**
     * Creates a new credit card payment strategy.
     *
     * @param cardNumber     Credit card number
     * @param cvv            CVV code
     * @param expiryDate     Expiry date in MM/YY format
     * @param cardholderName Name on the card
     */
    public CreditCardPayment(String cardNumber, String cvv, String expiryDate, String cardholderName) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
        this.cardholderName = cardholderName;
    }

    /**
     * Processes a credit card payment.
     *
     * @param amount Amount to be paid in EUR
     * @return PaymentResult indicating success or failure
     */
    @Override
    public PaymentResult processPayment(double amount) {
        if (!validateCardNumber()) {
            return new PaymentResult(false, "Invalid card number");
        }

        if (!validateCVV()) {
            return new PaymentResult(false, "Invalid CVV code");
        }

        if (!validateExpiryDate()) {
            return new PaymentResult(false, "Card has expired or invalid expiry date");
        }

        if (!validateCardholderName()) {
            return new PaymentResult(false, "Invalid cardholder name");
        }
        if (amount <= 0) {
            return new PaymentResult(false, "Amount must be greater than zero");
        }

        return new PaymentResult(true, String.format("Payment of %.2f€ processed successfully using card %s", amount,
                maskCardNumber(cardNumber)), generateTransactionId());
    }

    /**
     * Returns the name of the payment method.
     *
     * @return Payment method name
     */
    @Override
    public String getPaymentMethodName() {
        return "Credit Card";
    }

    // Helper methods you should use in processPayment()
    // DO NOT CHANGE THESE!

    /**
     * Validates card number using Luhn algorithm
     *
     * @return true, if the card number is valid, false otherwise
     */
    private boolean validateCardNumber() {
        if (cardNumber == null || cardNumber.isEmpty()) {
            return false;
        }

        // Remove whitespaces and dashes
        String cleanNumber = cardNumber.replaceAll("[\\s-]", "");

        // Check that number consists of only digits
        if (!cleanNumber.matches("\\d+")) {
            return false;
        }

        // Check for card number length
        if (cleanNumber.length() < MIN_CARD_LENGTH || cleanNumber.length() > MAX_CARD_LENGTH) {
            return false;
        }

        // Luhn algorithm
        return luhnCheck(cleanNumber);
    }

    /**
     * Luhn (mod 10) algorithm for card number validation
     *
     * @param cardNumber card number to check
     * @return true, if mod 10 algorithm check passes, false otherwise
     */
    private boolean luhnCheck(String cardNumber) {
        int sum = 0;
        boolean alternate = false;

        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(cardNumber.charAt(i));

            if (alternate) {
                digit *= 2;
                if (digit > LUHN_MAGIC_NUMBER) {
                    digit -= LUHN_MAGIC_NUMBER;
                }
            }

            sum += digit;
            alternate = !alternate;
        }

        return sum % LUHN_MOD == 0;
    }

    /**
     * Validates CVV code.
     *
     * @return true, if the CVV code is valid, false otherwise
     */
    private boolean validateCVV() {
        if (cvv == null) {
            return false;
        }
        return cvv.matches("\\d{3,4}");
    }

    /**
     * Validates expiration date and checks that the card has not expired
     *
     * @return true, if the expiration date is valid, false otherwise
     */
    private boolean validateExpiryDate() {
        if (expiryDate == null || !expiryDate.matches("\\d{2}/\\d{2}")) {
            return false;
        }

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yy");
            YearMonth expiry = YearMonth.parse(expiryDate, formatter);
            YearMonth now = YearMonth.now();
            return !expiry.isBefore(now);
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Validates the cardholders name
     *
     * @return true, if the cardholder name is valid, false otherwise
     */
    private boolean validateCardholderName() {
        if (cardholderName == null || cardholderName.trim().isEmpty()) {
            return false;
        }
        return cardholderName.trim().matches("[a-zA-Z\\s]{" + MIN_NAME_LENGTH + ",}");
    }

    /**
     * Obfuscates the card number to only show the last 4 digits
     *
     * @param cardNumber card number to obfuscate
     * @return masked card number
     */
    private String maskCardNumber(String cardNumber) {
        String cleanNumber = cardNumber.replaceAll("[\\s-]", "");
        if (cleanNumber.length() <= CARD_MASK_MIN_LENGTH) {
            return "****";
        }
        return "**** **** **** " + cleanNumber.substring(cleanNumber.length() - CARD_MASK_LAST_DIGITS);
    }

    /**
     * Generates an unique transaction id
     *
     * @return generated transaction id consisting of CC- and a UUID
     */
    private String generateTransactionId() {
        return "CC-" + UUID.randomUUID().toString().substring(0, UUID_SUBSTRING_LENGTH).toUpperCase();
    }
}
