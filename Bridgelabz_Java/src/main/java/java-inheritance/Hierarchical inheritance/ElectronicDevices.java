/*
 * Java Inheritance - Hierarchical Inheritance
 * Problem: Device, Mobile, and Laptop
 * Create a Device base class with Mobile and Laptop subclasses.
 * Demonstrate hierarchical inheritance with device-specific features.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Device {
    String brand;
    double price;

    Device(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    void displayDevice() {
        System.out.println("Brand: " + brand + ", Price: " + price);
    }
}

class Mobile extends Device {
    int cameraMP;

    Mobile(String brand, double price, int cameraMP) {
        super(brand, price);
        this.cameraMP = cameraMP;
    }

    /* Display mobile details */
    void display() {
        displayDevice();
        System.out.println("Camera: " + cameraMP + " MP");
    }
}

class Laptop extends Device {
    int ramGB;

    Laptop(String brand, double price, int ramGB) {
        super(brand, price);
        this.ramGB = ramGB;
    }

    /* Display laptop details */
    void display() {
        displayDevice();
        System.out.println("RAM: " + ramGB + " GB");
    }
}

public class ElectronicDevices {
    public static void main(String[] args) {
        Mobile mobile = new Mobile("Samsung", 30000, 64);
        Laptop laptop = new Laptop("Dell", 70000, 16);

        mobile.display();
        System.out.println();
        laptop.display();
    }
}
