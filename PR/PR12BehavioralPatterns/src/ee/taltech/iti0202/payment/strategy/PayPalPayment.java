package ee.taltech.iti0202.payment.strategy;

import ee.taltech.iti0202.payment.PaymentResult;

import java.util.UUID;

/**
 * PayPal payment strategy that processes payments through PayPal accounts.
 */
public class PayPalPayment implements PaymentStrategy {
    private static final int MIN_PASSWORD_LENGTH = 6;
    private static final int UUID_SUBSTRING_LENGTH = 8;

    private final String email;
    private final String password;

    /**
     * Creates a new PayPal payment strategy.
     *
     * @param email    PayPal account email
     * @param password PayPal account password
     */
    public PayPalPayment(String email, String password) {
        this.email = email;
        this.password = password;
    }

    /**
     * Processes a PayPal payment.
     *
     * @param amount Amount to be paid in EUR
     * @return PaymentResult indicating success or failure
     */
    @Override
    public PaymentResult processPayment(double amount) {
        if (!validateEmail()) {
            return new PaymentResult(false, "Invalid PayPal email address");
        }

        if (!validatePassword()) {
            return new PaymentResult(false, "Invalid password");
        }

        if (amount <= 0) {
            return new PaymentResult(false, "Amount must be greater than zero");
        }

        return new PaymentResult(true,
                String.format("PayPal payment of %.2f€ processed successfully for %s", amount, maskEmail(email)),
                generateTransactionId());
    }

    // Helper methods you should use in processPayment()
    // DO NOT CHANGE THESE!

    /**
     * Returns the name of the payment method.
     *
     * @return Payment method name
     */
    @Override
    public String getPaymentMethodName() {
        return "PayPal";
    }

    /**
     * Validates the PayPal account email address.
     * This is a crudely simplified version of email validation.
     *
     * @return true if email is valid, false otherwise
     */
    private boolean validateEmail() {
        if (email == null || email.isEmpty()) {
            return false;
        }

        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }

    /**
     * Validates the password of PayPal account.
     * This is a crudely simplified version where we only check for the length.
     * In reality authentication is done against PayPal servers, and we get a token with short lifespan in return.
     *
     * @return true if password is valid, false otherwise
     */
    private boolean validatePassword() {
        if (password == null) {
            return false;
        }
        return password.length() >= MIN_PASSWORD_LENGTH;
    }

    /**
     * Obfuscates the email address
     *
     * @param email email address to mask
     * @return masked email address
     */
    private String maskEmail(String email) {
        int atIndex = email.indexOf('@');
        if (atIndex <= 1) {
            return email.charAt(0) + "***@" + email.substring(atIndex + 1);
        }
        return email.charAt(0) + "***@" + email.substring(atIndex + 1);
    }

    /**
     * Generates an unique transaction id.
     *
     * @return unique transaction ID for PayPal
     */
    private String generateTransactionId() {
        return "PP-" + UUID.randomUUID().toString().substring(0, UUID_SUBSTRING_LENGTH).toUpperCase();
    }
}
