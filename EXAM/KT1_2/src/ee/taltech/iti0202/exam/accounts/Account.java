package ee.taltech.iti0202.exam.accounts;

public class Account {

    private int balance;

    /**
     * Creates an account with an initial balance.
     *
     * @param initialBalance initial balance, must be >= 0
     * @throws IllegalArgumentException if balance is negative
     */
    public Account(int initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException();
        }

        this.balance = initialBalance;
    }

    /**
     * Adds money to the account balance.
     *
     * @param amount amount to deposit, must be > 0
     * @throws IllegalArgumentException if amount <= 0
     */
    public void deposit(int amount) {
        validateAmount(amount);
        this.balance += amount;
    }

    /**
     * Attempts to withdraw money from the account.
     * Subclasses override this to apply account-specific rules.
     *
     * @param amount amount to withdraw, must be > 0
     * @return true if withdrawal succeeded; false otherwise
     * @throws IllegalArgumentException if amount <= 0
     */
    public boolean withdraw(int amount) {
        validateAmount(amount);
        // this.balance -= amount;
        return true;
    }

    /**
     * Returns current account balance.
     *
     * @return current balance
     */
    public int getBalance() {
        return this.balance;
    }

    /**
     * Updates the balance by a delta. Intended for subclasses only.
     *
     * @param delta change to apply to balance (may be negative)
     */
    protected void changeBalance(int delta) {
        this.balance = this.balance + delta;
    }

    /**
     * Validates that amount is strictly positive.
     *
     * @param amount amount to validate
     * @throws IllegalArgumentException if amount <= 0
     */
    protected void validateAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException();
        }
    }
}

