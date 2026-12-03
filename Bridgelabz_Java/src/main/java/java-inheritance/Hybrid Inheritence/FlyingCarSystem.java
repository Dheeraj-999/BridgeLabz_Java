/*
 * Java Inheritance - Hybrid Inheritance
 * Problem: Flying Car System
 * Create a Vehicle superclass, a Flyable interface, and a FlyingCar class that
 * extends Vehicle and implements Flyable. Demonstrates hybrid inheritance.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

interface Flyable {
    void fly(); // flying behavior
}

class Vehicle {
    String name;

    Vehicle(String name) {
        this.name = name;
    }

    void drive() {
        System.out.println(name + " is driving.");
    }
}

class FlyingCar extends Vehicle implements Flyable {
    FlyingCar(String name) {
        super(name);
    }

    // Implement fly behavior
    public void fly() {
        System.out.println(name + " is flying.");
    }
}

public class FlyingCarSystem {
    public static void main(String[] args) {
        FlyingCar fc = new FlyingCar("AeroX");
        fc.drive();
        fc.fly();
    }
}
