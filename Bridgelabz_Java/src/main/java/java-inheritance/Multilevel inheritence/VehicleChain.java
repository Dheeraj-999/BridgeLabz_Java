/*
 * Java Inheritance - Multilevel Inheritance
 * Problem: Vehicle, Car, and ElectricCar
 * Create a multilevel chain Vehicle -> Car -> ElectricCar and show details.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }
}

class Car extends Vehicle {
    int doors;

    Car(String brand, int doors) {
        super(brand);
        this.doors = doors;
    }
}

class ElectricCar extends Car {
    int batteryCapacity;

    ElectricCar(String brand, int doors, int batteryCapacity) {
        super(brand, doors);
        this.batteryCapacity = batteryCapacity;
    }

    /* Display electric car details */
    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Doors: " + doors);
        System.out.println("Battery: " + batteryCapacity + " kWh");
    }
}

public class VehicleChain {
    public static void main(String[] args) {
        ElectricCar ec = new ElectricCar("Tesla", 4, 75);
        ec.display();
    }
}
