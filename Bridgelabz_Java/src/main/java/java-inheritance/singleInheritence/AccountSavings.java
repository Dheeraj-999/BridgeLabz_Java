/*
 * Java Inheritance - Single Inheritance
 * Problem: Account and SavingsAccount
 * Create an Account class and SavingsAccount subclass. Add interest calculation
 * behavior in the child class.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Account {
    int accountNumber;
    double balance;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void displayBalance() {
        System.out.println("Account: " + accountNumber + ", Balance: " + balance);
    }
}

class SavingsAccount extends Account {
    double interestRate;

    SavingsAccount(int accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    // Calculate interest based on balance
    double calculateInterest() {
        return balance * interestRate / 100;
    }

    /* Display savings account details */
    void display() {
        displayBalance();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest: " + calculateInterest());
    }
}

public class AccountSavings {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount(101, 10000, 5);
        sa.display();
    }
}
