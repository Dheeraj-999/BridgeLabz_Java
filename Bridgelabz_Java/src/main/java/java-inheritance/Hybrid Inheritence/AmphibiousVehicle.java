/*
 * Java Inheritance - Hybrid Inheritance
 * Problem: Amphibious Vehicle System
 * Create a Vehicle superclass, a Sailable interface, and an AmphibiousCar class
 * that extends Vehicle and implements Sailable. Demonstrates hybrid inheritance.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

interface Sailable {
    void sail(); // sailing behavior
}

class Vehicle {
    String name;

    Vehicle(String name) {
        this.name = name;
    }

    void drive() {
        System.out.println(name + " is driving on road.");
    }
}

class AmphibiousCar extends Vehicle implements Sailable {
    AmphibiousCar(String name) {
        super(name);
    }

    // Implement sailing behavior
    public void sail() {
        System.out.println(name + " is sailing on water.");
    }
}

public class AmphibiousVehicle {
    public static void main(String[] args) {
        AmphibiousCar av = new AmphibiousCar("HydroCar");
        av.drive();
        av.sail(); // hybrid behavior
    }
}
