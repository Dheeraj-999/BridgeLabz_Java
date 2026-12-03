/*
 * Java Inheritance - Hierarchical Inheritance
 * Problem: Account, Savings, and Current
 * Create an Account base class with Savings and Current subclasses.
 * Each subclass displays its own account type and details.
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

    void showBalance() {
        System.out.println("Account No: " + accountNo + ", Balance: " + balance);
    }
}

class Savings extends Account {
    double interestRate;

    Savings(int accountNo, double balance, double interestRate) {
        super(accountNo, balance);
        this.interestRate = interestRate;
    }

    /* Display savings account details */
    void display() {
        System.out.println("Type: Savings");
        showBalance();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

class Current extends Account {
    double overdraftLimit;

    Current(int accountNo, double balance, double overdraftLimit) {
        super(accountNo, balance);
        this.overdraftLimit = overdraftLimit;
    }

    /* Display current account details */
    void display() {
        System.out.println("Type: Current");
        showBalance();
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}

public class AccountTypes {
    public static void main(String[] args) {
        Savings s = new Savings(101, 20000, 4.5);
        Current c = new Current(102, 50000, 10000);

        s.display();
        System.out.println();
        c.display();
    }
}
