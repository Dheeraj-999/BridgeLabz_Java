/*
 * Java Constructors - Instance, Class Variables, Methods
 * Problem: Bank Account Counter
 * Create a BankAccount class with instance variables accountHolder and balance,
 * and a static variable totalAccounts. Increment totalAccounts in constructor.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class BankAccount {
    String accountHolder;       // instance variable
    double balance;             // instance variable
    static int totalAccounts = 0; // class variable

    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        totalAccounts++; // increment on every new account
    }

    // Instance method to display account info
    void display() {
        System.out.println("Holder: " + accountHolder + ", Balance: " + balance);
    }

    // Class method to show total accounts
    static void showTotalAccounts() {
        System.out.println("Total Accounts: " + totalAccounts);
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("Dheeraj", 5000);
        BankAccount a2 = new BankAccount("Rahul", 8000);

        a1.display();
        a2.display();
        BankAccount.showTotalAccounts(); // display shared count
    }
}
