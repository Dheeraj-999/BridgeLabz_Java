/*
 * Java Inheritance - Hybrid Inheritance
 * Problem: Smart Device System
 * Create a Device superclass, a Camera interface, and a SmartPhone class that
 * extends Device and implements Camera. Demonstrates hybrid inheritance.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

interface Camera {
    void takePhoto(); // interface behavior
}

class Device {
    String brand;

    Device(String brand) {
        this.brand = brand;
    }

    void powerOn() {
        System.out.println(brand + " device powered on.");
    }
}

class SmartPhone extends Device implements Camera {
    String model;

    SmartPhone(String brand, String model) {
        super(brand);
        this.model = model;
    }

    // Implement camera behavior
    public void takePhoto() {
        System.out.println(model + " is taking a photo.");
    }

    /* Display smartphone details */
    void display() {
        System.out.println("Brand: " + brand + ", Model: " + model);
    }
}

public class SmartDevice {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone("Samsung", "Galaxy S24");
        phone.powerOn();
        phone.takePhoto();
        phone.display();
    }
}
