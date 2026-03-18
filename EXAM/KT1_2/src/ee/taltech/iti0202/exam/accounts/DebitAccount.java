package ee.taltech.iti0202.exam.accounts;

public class DebitAccount extends Account {

    /**
     * Creates a debit account with an initial balance.
     *
     * @param initialBalance initial balance, must be >= 0
     */
    public DebitAccount(int initialBalance) {
        super(initialBalance);
    }

    @Override
    public boolean withdraw(int amount) {
        if (this.getBalance() - amount < 0) {
            return false;
        }

        return super.withdraw(amount);
    }
}

