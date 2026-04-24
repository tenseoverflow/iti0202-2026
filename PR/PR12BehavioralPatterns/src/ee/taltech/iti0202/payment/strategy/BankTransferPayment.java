package ee.taltech.iti0202.payment.strategy;

import ee.taltech.iti0202.payment.PaymentResult;

import java.util.UUID;

/**
 * Bank transfer payment strategy that processes payments through IBAN bank accounts.
 */
public class BankTransferPayment implements PaymentStrategy {
    private static final int MIN_IBAN_LENGTH = 15;
    private static final int MAX_IBAN_LENGTH = 34;
    private static final int MIN_NAME_LENGTH = 2;
    private static final int IBAN_REARRANGE_LENGTH = 4;
    private static final int LETTER_TO_NUMBER_OFFSET = 55;
    private static final int IBAN_CHECKSUM_MOD = 97;
    private static final int IBAN_MASK_MIN_LENGTH = 6;
    private static final int IBAN_MASK_LAST_DIGITS = 4;
    private static final int UUID_SUBSTRING_LENGTH = 8;
    private static final int BASE_TEN = 10;

    private final String iban;
    private final String accountHolderName;
    private final String bankName;

    /**
     * Creates a new bank transfer payment strategy.
     *
     * @param iban              IBAN account number
     * @param accountHolderName Name of the account holder
     * @param bankName          Name of the bank
     */
    public BankTransferPayment(String iban, String accountHolderName, String bankName) {
        this.iban = iban;
        this.accountHolderName = accountHolderName;
        this.bankName = bankName;
    }

    /**
     * Processes a bank transfer payment.
     *
     * @param amount Amount to be paid in EUR
     * @return PaymentResult indicating success or failure
     */
    @Override
    public PaymentResult processPayment(double amount) {
        if (!validateIBAN()) {
            return new PaymentResult(false, "Invalid IBAN format");
        }

        if (!validateAccountHolderName()) {
            return new PaymentResult(false, "Invalid account holder name");
        }
        if (amount <= 0) {
            return new PaymentResult(false, "Amount must be greater than zero");
        }

        return new PaymentResult(true,
                String.format("Bank transfer of %.2f€ initiated to %s (%s). Processing time: 1-3 business days", amount,
                        maskIBAN(iban), bankName == null || bankName.isEmpty() ? "Unknown Bank" : bankName),
                generateTransactionId());
    }

    /**
     * Returns the name of the payment method.
     *
     * @return Payment method name
     */
    @Override
    public String getPaymentMethodName() {
        return "Bank Transfer";
    }

    // Helper methods you should use in processPayment()
    // DO NOT CHANGE THESE!

    /**
     * Validates IBAN format and checksum
     * <p>
     * IBAN consists of:
     * - 2-letter country code (ex: EE)
     * - 2 check digits
     * - Up to 30 characters
     * <p>
     * Example Estonian IBAN: EE382200221020145685
     *
     * @return true if IBAN is valid, false otherwise
     */
    private boolean validateIBAN() {
        if (iban == null || iban.isEmpty()) {
            return false;
        }

        // Remove whitespaces
        String cleanIban = iban.replaceAll("\\s", "");

        // Check for format
        if (!cleanIban.matches("^[A-Z]{2}\\d{2}[A-Z0-9]{1,30}$")) {
            return false;
        }

        // Check for IBAN length
        int length = cleanIban.length();
        if (length < MIN_IBAN_LENGTH || length > MAX_IBAN_LENGTH) {
            return false;
        }

        // Validate check digits
        return validateIBANChecksum(cleanIban);
    }

    /**
     * Validate IBAN check digits using mod97 algorithm
     *
     * @param iban IBAN string to validate
     * @return true if checksum is valid, false otherwise
     */
    private boolean validateIBANChecksum(String iban) {
        // Shift the first 4 characters to the end
        String rearranged = iban.substring(IBAN_REARRANGE_LENGTH) + iban.substring(0, IBAN_REARRANGE_LENGTH);

        // Replace letters with numbers (A=10, B=11, ..., Z=35)
        StringBuilder numericString = new StringBuilder();
        for (char c : rearranged.toCharArray()) {
            if (Character.isDigit(c)) {
                numericString.append(c);
            } else {
                numericString.append((int) c - LETTER_TO_NUMBER_OFFSET); // A=10, B=11, etc.
            }
        }

        // Calculate mod 97
        String num = numericString.toString();
        int remainder = 0;
        for (int i = 0; i < num.length(); i++) {
            int digit = Character.getNumericValue(num.charAt(i));
            remainder = (remainder * BASE_TEN + digit) % IBAN_CHECKSUM_MOD;
        }

        return remainder == 1;
    }

    /**
     * Validates account holder name
     *
     * @return true if account holder name is valid, false otherwise
     */
    private boolean validateAccountHolderName() {
        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            return false;
        }
        return accountHolderName.trim().length() >= MIN_NAME_LENGTH;
    }

    /**
     * Obfuscates the IBAN number by only leaving the country code and the 4 last numbers visible.
     *
     * @param iban IBAN string to mask
     * @return masked IBAN string
     */
    private String maskIBAN(String iban) {
        String cleanIban = iban.replaceAll("\\s", "");
        if (cleanIban.length() <= IBAN_MASK_MIN_LENGTH) {
            return cleanIban.substring(0, 2) + "****";
        }
        return cleanIban.substring(0, IBAN_REARRANGE_LENGTH) + " **** **** " + cleanIban.substring(
                cleanIban.length() - IBAN_MASK_LAST_DIGITS);
    }

    /**
     * Generates an unique transaction id.
     *
     * @return unique transaction ID for bank transfer
     */
    private String generateTransactionId() {
        return "BT-" + UUID.randomUUID().toString().substring(0, UUID_SUBSTRING_LENGTH).toUpperCase();
    }
}
