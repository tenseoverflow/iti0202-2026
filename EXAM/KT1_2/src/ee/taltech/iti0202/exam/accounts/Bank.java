package ee.taltech.iti0202.exam.accounts;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts = new ArrayList<>();

    /**
     * Adds an account to the bank.
     * Null accounts are ignored.
     *
     * @param account account to add
     */
    public void addAccount(Account account) {
        if (account == null) {
            return;
        }

        accounts.add(account);
    }

    /**
     * Returns the total balance across all accounts.
     *
     * @return sum of getBalance() for all accounts
     */
    public int totalBalance() {
        int sum = 0;
        for (Account account : accounts) {
            sum += account.getBalance();
        }
        return sum;
    }

    /**
     * Deposits the given amount into every account.
     *
     * @param amount amount to deposit, must be > 0
     * @throws IllegalArgumentException if amount <= 0
     */
    public void depositToAll(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException();
        }

        for (Account account : accounts) {
            account.deposit(amount);
        }
    }

    /**
     * Returns the account with the highest balance.
     * If the bank has no accounts, returns null.
     *
     * @return account with maximum balance, or null if no accounts
     */
    public Account richestAccount() {
        if (accounts.isEmpty()) {
            return null;
        }

        Account highestAccount = accounts.getFirst();
        for (Account account : accounts) {
            if (highestAccount.getBalance() < account.getBalance()) {
                highestAccount = account;
            }
        }
        return highestAccount;
    }

    /**
     * Returns the list of all accounts in the bank.
     *
     * @return list of accounts
     */
    public List<Account> getAccounts() {
        return accounts;
    }
}

