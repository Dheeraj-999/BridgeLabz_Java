/*
 * Java Constructors, Level 1
 * Create a BankAccount class with attributes accountNumber, accountHolder, and balance.
 * Provide default and parameterized constructors and a method to display account details.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class BankAccount {
    String accountNumber;
    String accountHolder;
    double balance;

    // Default constructor
    BankAccount() {
        this.accountNumber = "0000";
        this.accountHolder = "Unknown";
        this.balance = 0.0;
    }

    // Parameterized constructor
    BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    /* Display account details */
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
        System.out.println();
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount(); // default
        BankAccount acc2 = new BankAccount("ACC123", "Dheeraj", 25000); // parameterized

        acc1.display();
        acc2.display();
    }
}
