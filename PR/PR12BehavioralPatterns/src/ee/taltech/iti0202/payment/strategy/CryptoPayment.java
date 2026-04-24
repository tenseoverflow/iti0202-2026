package ee.taltech.iti0202.payment.strategy;

import ee.taltech.iti0202.payment.PaymentResult;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Cryptocurrency payment strategy that supports Bitcoin, Ethereum, and USDT payments.
 */
public class CryptoPayment implements PaymentStrategy {
    private static final int MIN_AMOUNT = 0;
    private static final int MIN_ADDRESS_LENGTH_FOR_FULL_MASK = 10;
    private static final int SHORT_MASK_VISIBLE_CHARS = 4;
    private static final int FULL_MASK_PREFIX_LENGTH = 6;
    private static final int FULL_MASK_SUFFIX_LENGTH = 4;
    private static final int TRANSACTION_ID_LENGTH = 16;
    private static final double BITCOIN_EXCHANGE_RATE = 0.000025;
    private static final double ETHEREUM_EXCHANGE_RATE = 0.00045;
    private static final double USDT_EXCHANGE_RATE = 1.08;

    private final String walletAddress;
    private final CryptoCurrency cryptocurrency;

    // Simulated exchange rates (eur to crypto)
    private static final Map<CryptoCurrency, Double> EXCHANGE_RATES = new HashMap<>();

    // Static initializer, gets executed when class is loaded
    // You can think of this as a static constructor
    static {
        EXCHANGE_RATES.put(CryptoCurrency.BITCOIN, BITCOIN_EXCHANGE_RATE);    // ~40,000 EUR per BTC
        EXCHANGE_RATES.put(CryptoCurrency.ETHEREUM, ETHEREUM_EXCHANGE_RATE);    // ~2,200 EUR per ETH
        EXCHANGE_RATES.put(CryptoCurrency.USDT, USDT_EXCHANGE_RATE);           // ~0.93 EUR per USDT
    }

    /**
     * Creates a new cryptocurrency payment strategy.
     *
     * @param walletAddress Cryptocurrency wallet address
     * @param cryptocurrency Type of cryptocurrency to use
     */
    public CryptoPayment(String walletAddress, CryptoCurrency cryptocurrency) {
        this.walletAddress = walletAddress;
        this.cryptocurrency = cryptocurrency;
    }

    /**
     * Processes a cryptocurrency payment.
     *
     * @param amount Amount to be paid in EUR
     * @return PaymentResult indicating success or failure
     */
    @Override
    public PaymentResult processPayment(double amount) {
        if (!validateWalletAddress()) {
            return new PaymentResult(false, "Invalid wallet address for " + cryptocurrency.getSymbol());
        }

        if (amount <= MIN_AMOUNT) {
            return new PaymentResult(false, "Amount must be greater than zero");
        }

        double cryptoAmount = convertToCrypto(amount);

        String transactionId = generateTransactionId();
        String maskedWallet = maskWalletAddress(walletAddress);

        return new PaymentResult(
                true,
                String.format("Crypto payment: %.2f€ = %.8f %s sent to %s",
                        amount, cryptoAmount, cryptocurrency.getSymbol(), maskedWallet),
                transactionId
        );
    }

    /**
     * Returns the name of the payment method.
     *
     * @return Payment method name including cryptocurrency type
     */
    @Override
    public String getPaymentMethodName() {
        return "Cryptocurrency (" + cryptocurrency.getName() + ")";
    }

    // Helper methods you should use in processPayment()
    // DO NOT CHANGE THESE!

    /**
     * Validates wallet address
     *
     * @return true if wallet address is valid for the selected cryptocurrency, false otherwise
     */
    private boolean validateWalletAddress() {
        if (walletAddress == null || walletAddress.isEmpty()) {
            return false;
        }

        return switch (cryptocurrency) {
            case BITCOIN -> validateBitcoinAddress();
            case ETHEREUM -> validateEthereumAddress();
            case USDT -> validateUSDTAddress();
        };
    }

    /**
     * Validates bitcoin wallet address.
     * Bitcoin addresses start with a 1, 3 or bc1 and are 26-35 characters long.
     *
     * @return true if Bitcoin address is valid, false otherwise
     */
    private boolean validateBitcoinAddress() {
        return walletAddress.matches("^(1|3|bc1)[a-zA-Z0-9]{25,34}$");
    }

    /**
     * Validates ethereum wallet address.
     * Ethereum addresses are 42 characters long and start with 0x.
     *
     * @return true if Ethereum address is valid, false otherwise
     */
    private boolean validateEthereumAddress() {
        return walletAddress.matches("^0x[a-fA-F0-9]{40}$");
    }

    /**
     * Validates USDT (Tether) wallet address.
     * USDT (Tether) uses the same format as Ethereum
     *
     * @return true if USDT address is valid, false otherwise
     */
    private boolean validateUSDTAddress() {
        return validateEthereumAddress();
    }

    /**
     * Converts EUR to defined crypto
     *
     * @param euroAmount amount in EUR to convert
     * @return equivalent amount in the selected cryptocurrency
     */
    private double convertToCrypto(double euroAmount) {
        Double rate = EXCHANGE_RATES.get(cryptocurrency);
        if (rate == null) {
            throw new IllegalStateException("Exchange rate not found for " + cryptocurrency);
        }
        return euroAmount * rate;
    }

    /**
     * Obfuscates the wallet address by only showing the first 6 and last 4 characters of the address
     *
     * @param address wallet address to mask
     * @return masked wallet address
     */
    private String maskWalletAddress(String address) {
        if (address.length() <= MIN_ADDRESS_LENGTH_FOR_FULL_MASK) {
            return address.substring(0, SHORT_MASK_VISIBLE_CHARS) + "****";
        }
        return address.substring(0, FULL_MASK_PREFIX_LENGTH) + "..."
                + address.substring(address.length() - FULL_MASK_SUFFIX_LENGTH);
    }

    /**
     * Generates an unique transaction id
     *
     * @return unique transaction ID for cryptocurrency payment
     */
    private String generateTransactionId() {
        return cryptocurrency.getSymbol() + "-"
                + UUID.randomUUID().toString()
                        .replace("-", "")
                        .substring(0, TRANSACTION_ID_LENGTH)
                        .toUpperCase();
    }

    /**
     * Enumeration of supported cryptocurrencies.
     */
    public enum CryptoCurrency {
        BITCOIN("Bitcoin", "BTC"),
        ETHEREUM("Ethereum", "ETH"),
        USDT("Tether", "USDT");

        private final String name;
        private final String symbol;

        /**
         * Creates a cryptocurrency with name and symbol.
         *
         * @param name Full name of the cryptocurrency
         * @param symbol Trading symbol (e.g., BTC, ETH)
         */
        CryptoCurrency(String name, String symbol) {
            this.name = name;
            this.symbol = symbol;
        }

        /**
         * Returns the full name of the cryptocurrency.
         *
         * @return Cryptocurrency name
         */
        public String getName() {
            return name;
        }

        /**
         * Returns the trading symbol of the cryptocurrency.
         *
         * @return Trading symbol
         */
        public String getSymbol() {
            return symbol;
        }
    }
}
