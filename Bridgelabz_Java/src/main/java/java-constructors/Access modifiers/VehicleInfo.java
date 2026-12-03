/*
 * Java Constructors - Access Modifiers
 * Problem: Vehicle Information
 * Create a Vehicle class with public vehicleNumber, protected ownerName, and private price.
 * Use getter/setter for private field and demonstrate access.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Vehicle {
    public String vehicleNumber;  // public - accessible everywhere
    protected String ownerName;   // protected - accessible in subclass/package
    private double price;         // private - controlled access

    // Setter for price
    public void setPrice(double price) {
        this.price = price;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }
}

class Car extends Vehicle {
    String model;

    /* Display vehicle and car details */
    void display() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Price: " + getPrice());
        System.out.println("Model: " + model);
    }
}

public class VehicleInfo {
    public static void main(String[] args) {
        Car car = new Car();

        car.vehicleNumber = "RJ14AB1234";
        car.ownerName = "Dheeraj";
        car.setPrice(800000);
        car.model = "Sedan";

        car.display(); // display details
    }
}
