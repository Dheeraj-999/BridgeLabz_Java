/*
 * Java Inheritance - Single Inheritance
 * Problem: Device and Laptop
 * Create a Device class and Laptop subclass. Demonstrate single inheritance with
 * device properties and laptop-specific properties.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Device {
    String brand;
    boolean powerOn;

    Device(String brand) {
        this.brand = brand;
        this.powerOn = false;
    }

    // Method to turn device on
    void turnOn() {
        powerOn = true;
        System.out.println(brand + " device is now ON.");
    }
}

class Laptop extends Device {
    int ramGB;

    Laptop(String brand, int ramGB) {
        super(brand);
        this.ramGB = ramGB;
    }

    /* Display laptop details */
    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + ramGB + " GB");
        System.out.println("Power On: " + powerOn);
    }
}

public class DeviceLaptop {
    public static void main(String[] args) {
        Laptop laptop = new Laptop("Dell", 16);
        laptop.turnOn(); // inherited method
        laptop.display();
    }
}
