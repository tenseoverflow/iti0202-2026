package ee.taltech.iti0202.sealed.fee;

import ee.taltech.iti0202.sealed.payment.Payment;

import java.math.BigDecimal;

/**
 * Calculates transaction fees based on the payment type.
 *
 * <p>Fee structure:
 * <ul>
 *   <li>CreditCard: 1.5% of amount + €0.30 fixed fee</li>
 *   <li>BankTransfer: €0.50 flat fee, free for amounts at or above €1000</li>
 *   <li>Crypto: 0.5% of amount + a per-currency network fee (BTC: €2.50, ETH: €1.00, other: €0.50)</li>
 * </ul>
 */
public class FeeCalculator {

    private static final BigDecimal CREDIT_CARD_RATE = new BigDecimal("0.015");
    private static final BigDecimal CREDIT_CARD_FIXED_FEE = new BigDecimal("0.30");
    private static final BigDecimal BANK_TRANSFER_FEE = new BigDecimal("0.50");
    private static final BigDecimal BANK_TRANSFER_FREE_THRESHOLD = new BigDecimal("1000");
    private static final BigDecimal CRYPTO_RATE = new BigDecimal("0.005");
    private static final BigDecimal CRYPTO_BTC_NETWORK_FEE = new BigDecimal("2.50");
    private static final BigDecimal CRYPTO_ETH_NETWORK_FEE = new BigDecimal("1.00");
    private static final BigDecimal CRYPTO_DEFAULT_NETWORK_FEE = new BigDecimal("0.50");
    private static final int SCALE = 2;

    /**
     * Calculates the fee for the given payment.
     *
     * @param payment the payment to calculate fee for
     * @return the transaction fee, rounded to 2 decimal places (HALF_UP)
     */
    public BigDecimal calculate(Payment payment) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

}
