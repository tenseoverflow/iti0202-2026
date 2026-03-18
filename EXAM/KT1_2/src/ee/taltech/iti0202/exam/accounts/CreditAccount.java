package ee.taltech.iti0202.exam.accounts;

public class CreditAccount extends Account {

    private int creditLimit;

    /**
     * Creates a credit account with an initial balance and credit limit.
     *
     * @param initialBalance initial balance, must be >= 0
     * @param creditLimit allowed overdraft limit, must be >= 0
     * @throws IllegalArgumentException if creditLimit is negative
     */
    public CreditAccount(int initialBalance, int creditLimit) {
        super(initialBalance);

        if (creditLimit < 0) {
            throw new IllegalArgumentException();
        }

        this.creditLimit = creditLimit;
    }

    @Override
    public boolean withdraw(int amount) {
        if (this.getBalance() - amount < -creditLimit) {
            throw new IllegalArgumentException();
        }

        return super.withdraw(amount);
    }

    @Override
    public int getBalance() {
        return super.getBalance();
    }

    @Override
    protected void validateAmount(int amount) {
        if (amount + creditLimit <= 0) {
            throw new IllegalArgumentException();
        }
    }
}

