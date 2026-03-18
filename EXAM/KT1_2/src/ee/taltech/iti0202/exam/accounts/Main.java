package ee.taltech.iti0202.exam.accounts;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Account debit = new DebitAccount(100);
        Account credit = new CreditAccount(50, 100);

        System.out.println("Initial balances:");
        System.out.println("Debit: " + debit.getBalance());   // 100
        System.out.println("Credit: " + credit.getBalance()); // 50

        debit.deposit(25);
        System.out.println("Debit after deposit 25: " + debit.getBalance()); // 125

        System.out.println("Debit withdraw 200 (should fail): " + debit.withdraw(200)); // false
        System.out.println("Debit balance: " + debit.getBalance()); // 125

        System.out.println("Credit withdraw 120 (should succeed): " + credit.withdraw(120)); // true
        System.out.println("Credit balance: " + credit.getBalance()); // -70

        System.out.println("Credit withdraw 50 (should fail, limit exceeded): " + credit.withdraw(50)); // false
        System.out.println("Credit balance: " + credit.getBalance()); // -70

        List<Account> accounts = Arrays.asList(debit, credit);
        for (Account a : accounts) {
            a.deposit(10);
        }

        System.out.println("After depositing 10 to both accounts:");
        System.out.println("Debit: " + debit.getBalance());   // 135
        System.out.println("Credit: " + credit.getBalance()); // -60
    }
}

