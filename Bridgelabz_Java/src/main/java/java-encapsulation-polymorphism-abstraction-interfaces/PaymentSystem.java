/*
 * OOP - Encapsulation, Polymorphism, Abstraction, Interfaces
 * Problem: Payment System
 * Create an abstract class Payment with private fields and abstract method pay().
 * Extend into CreditCardPayment and UPIPayment. Use a Refundable interface.
 * Demonstrate encapsulation, abstraction, polymorphism, and interface usage.
 *
 * Author: Dheeraj Buchha
 * Date: 04-10-2026
 */

interface Refundable {
    void refund(double amount); // refund capability
}

abstract class Payment {
    private double amount;   // encapsulated amount
    private String payerName;

    Payment(String payerName, double amount) {
        this.payerName = payerName;
        this.amount = amount;
    }

    public double getAmount() { return amount; }
    public String getPayerName() { return payerName; }

    // Abstract payment behavior
    abstract void pay();
}

class CreditCardPayment extends Payment implements Refundable {
    CreditCardPayment(String payerName, double amount) {
        super(payerName, amount);
    }

    @Override
    void pay() {
        System.out.println(getPayerName() + " paid " + getAmount() + " using Credit Card.");
    }

    public void refund(double amount) {
        System.out.println("Refunded " + amount + " to Credit Card.");
    }
}

class UPIPayment extends Payment implements Refundable {
    UPIPayment(String payerName, double amount) {
        super(payerName, amount);
    }

    @Override
    void pay() {
        System.out.println(getPayerName() + " paid " + getAmount() + " using UPI.");
    }

    public void refund(double amount) {
        System.out.println("Refunded " + amount + " to UPI.");
    }
}

public class PaymentSystem {
    public static void main(String[] args) {
        // Polymorphic payment processing
        Payment p1 = new CreditCardPayment("Dheeraj", 2500);
        Payment p2 = new UPIPayment("Rahul", 1200);

        p1.pay();
        ((Refundable) p1).refund(500);
        System.out.println();
        p2.pay();
        ((Refundable) p2).refund(200);
    }
}
