/*
 * Java Inheritance - Hybrid Inheritance
 * Problem: Electric Bike System
 * Create a Vehicle superclass, a Rechargeable interface, and an ElectricBike class
 * that extends Vehicle and implements Rechargeable. Demonstrates hybrid inheritance.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

interface Rechargeable {
    void recharge(); // recharge behavior
}

class Vehicle {
    String model;

    Vehicle(String model) {
        this.model = model;
    }

    void ride() {
        System.out.println(model + " is being ridden.");
    }
}

class ElectricBike extends Vehicle implements Rechargeable {
    ElectricBike(String model) {
        super(model);
    }

    // Implement recharge behavior
    public void recharge() {
        System.out.println(model + " is recharging.");
    }
}

public class ElectricBikeSystem {
    public static void main(String[] args) {
        ElectricBike eb = new ElectricBike("Hero Electric");
        eb.ride();
        eb.recharge();
    }
}
