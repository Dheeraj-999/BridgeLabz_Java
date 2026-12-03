/*
 * Java Constructors - Access Modifiers
 * Problem: Bank Account Details
 * Create a BankAccount class with public accountNumber, protected accountHolder, and private balance.
 * Provide public getter/setter for balance and display details from main.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class BankAccount {
    public String accountNumber;   // public field
    protected String accountHolder; // protected field
    private double balance;        // private field

    // Setter for balance
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    /* Display account information */
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class BankAccountDetails {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        account.accountNumber = "ACC999";
        account.accountHolder = "Dheeraj";
        account.setBalance(45000);

        account.display(); // show details
    }
}
