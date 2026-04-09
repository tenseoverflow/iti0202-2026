package ee.taltech.iti0202.sealed.payment;

import java.math.BigDecimal;

/**
 * Represents a cryptocurrency payment.
 *
 * <p>walletAddress: recipient's wallet address<br>
 * currency: token symbol, supported values are BTC, ETH, USDT<br>
 * amount: payment amount</p>
 */
public record CryptoPayment(
        String walletAddress,
        String currency,
        BigDecimal amount) implements Payment {
}
