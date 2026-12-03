/*
 * Java Inheritance - Multilevel Inheritance
 * Problem: Account, SavingsAccount, and PremiumSavings
 * Create a multilevel chain adding features at each level.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Account {
    int accountNo;
    double balance;

    Account(int accountNo, double balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }
}

class SavingsAccount extends Account {
    double interestRate;

    SavingsAccount(int accountNo, double balance, double interestRate) {
        super(accountNo, balance);
        this.interestRate = interestRate;
    }
}

class PremiumSavings extends SavingsAccount {
    double bonusRate;

    PremiumSavings(int accountNo, double balance, double interestRate, double bonusRate) {
        super(accountNo, balance, interestRate);
        this.bonusRate = bonusRate;
    }

    /* Display premium savings details */
    void display() {
        System.out.println("Account: " + accountNo);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Bonus Rate: " + bonusRate);
    }
}

public class AccountChain {
    public static void main(String[] args) {
        PremiumSavings ps = new PremiumSavings(101, 50000, 4.0, 1.0);
        ps.display();
    }
}
