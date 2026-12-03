/*
 * Java Inheritance - Hierarchical Inheritance
 * Problem: Vehicle, Bike, and Truck
 * Create a Vehicle base class with Bike and Truck subclasses demonstrating
 * hierarchical inheritance with unique attributes.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Vehicle {
    String brand;
    int maxSpeed;

    Vehicle(String brand, int maxSpeed) {
        this.brand = brand;
        this.maxSpeed = maxSpeed;
    }

    void displayBase() {
        System.out.println("Brand: " + brand + ", Max Speed: " + maxSpeed);
    }
}

class Bike extends Vehicle {
    boolean hasCarrier;

    Bike(String brand, int maxSpeed, boolean hasCarrier) {
        super(brand, maxSpeed);
        this.hasCarrier = hasCarrier;
    }

    /* Display bike details */
    void display() {
        displayBase();
        System.out.println("Has Carrier: " + hasCarrier);
    }
}

class Truck extends Vehicle {
    double loadCapacity;

    Truck(String brand, int maxSpeed, double loadCapacity) {
        super(brand, maxSpeed);
        this.loadCapacity = loadCapacity;
    }

    /* Display truck details */
    void display() {
        displayBase();
        System.out.println("Load Capacity: " + loadCapacity + " tons");
    }
}

public class VehicleTypes {
    public static void main(String[] args) {
        Bike bike = new Bike("Honda", 120, true);
        Truck truck = new Truck("Tata", 90, 15.5);

        bike.display();
        System.out.println();
        truck.display();
    }
}
