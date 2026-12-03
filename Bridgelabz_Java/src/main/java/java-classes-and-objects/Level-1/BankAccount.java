/*
 * Java Classes and Objects, Level 1
 * Program to Simulate a Simple Bank Account
 * Problem Statement: Write a program to create a BankAccount class with attributes
 * accountHolder, accountNumber, and balance. Add methods to deposit, withdraw,
 * and display the current balance.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

public class BankAccount {
    String accountHolder; // name of account holder
    int accountNumber;    // account number
    double balance;       // current balance

    // Method to deposit money
    void deposit(double amount) {
        balance += amount; // add amount to balance
        System.out.println("Deposited: " + amount);
    }

    // Method to withdraw money if sufficient balance exists
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount; // deduct amount
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    /* Display current account balance */
    void displayBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount(); // create account object

        account.accountHolder = "Dheeraj";
        account.accountNumber = 12345;
        account.balance = 10000;

        account.deposit(2000);
        account.withdraw(1500);
        account.displayBalance();
    }
}
