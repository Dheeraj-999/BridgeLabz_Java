/*
 * Java Inheritance - Single Inheritance
 * Problem: Vehicle and Car
 * Create a Vehicle class with basic attributes and a Car class that extends Vehicle.
 * Display details using inherited and child class members.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Vehicle {
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    // Method in parent class
    void displayVehicle() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    int doors;

    Car(String brand, int speed, int doors) {
        super(brand, speed); // call parent constructor
        this.doors = doors;
    }

    /* Display car details including inherited properties */
    void displayCar() {
        displayVehicle();
        System.out.println("Doors: " + doors);
    }
}

public class VehicleSystem {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 180, 4);
        car.displayCar(); // show all details
    }
}
