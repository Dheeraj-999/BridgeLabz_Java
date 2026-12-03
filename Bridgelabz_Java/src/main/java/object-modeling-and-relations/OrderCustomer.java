/*
 * Object Modeling and Relations
 * Problem: Customer and Orders (Association)
 * Model a Customer associated with multiple Orders. Demonstrates association
 * where a customer places orders.
 *
 * Author: Dheeraj Buchha
 * Date: 05-10-2026
 */

import java.util.ArrayList;

class Order {
    int orderId;
    String product;

    Order(int orderId, String product) {
        this.orderId = orderId;
        this.product = product;
    }

    void display() {
        System.out.println("Order ID: " + orderId + ", Product: " + product);
    }
}

class Customer {
    String name;
    ArrayList<Order> orders = new ArrayList<>(); // association

    Customer(String name) {
        this.name = name;
    }

    void placeOrder(Order order) {
        orders.add(order); // associate order with customer
    }

    /* Display customer orders */
    void display() {
        System.out.println("Customer: " + name);
        for (Order o : orders) {
            o.display();
        }
    }
}

public class OrderCustomer {
    public static void main(String[] args) {
        Customer customer = new Customer("Dheeraj");
        customer.placeOrder(new Order(1, "Laptop"));
        customer.placeOrder(new Order(2, "Mouse"));

        customer.display();
    }
}
