/*
 * Java Keywords - static, final, this, instanceof
 * Problem: Bank System
 * Create a BankAccount class using static for bank name, final for account number,
 * this in constructor, and instanceof before displaying details.
 *
 * Author: Dheeraj Buchha
 * Date: 30-09-2026
 */

class BankAccount {
    static String bankName = "National Bank"; // shared across accounts
    static int totalAccounts = 0;

    String accountHolder;
    double balance;
    final String accountNumber; // final - cannot change

    BankAccount(String accountHolder, double balance, String accountNumber) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.accountNumber = accountNumber;
        totalAccounts++;
    }

    // Static method to show total accounts
    static void showTotalAccounts() {
        System.out.println("Total Accounts: " + totalAccounts);
    }

    /* Display account details */
    void display() {
        System.out.println("Bank: " + bankName);
        System.out.println("Holder: " + accountHolder);
        System.out.println("Account No: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("Dheeraj", 10000, "ACC101");
        BankAccount a2 = new BankAccount("Rahul", 20000, "ACC102");

        if (a1 instanceof BankAccount) {
            a1.display();
        }
        System.out.println();
        if (a2 instanceof BankAccount) {
            a2.display();
        }
        System.out.println();
        BankAccount.showTotalAccounts();
    }
}
