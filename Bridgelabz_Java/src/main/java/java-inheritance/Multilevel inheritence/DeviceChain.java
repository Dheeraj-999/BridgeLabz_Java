/*
 * Java Inheritance - Multilevel Inheritance
 * Problem: Device, Computer, and Laptop
 * Create a multilevel inheritance chain: Device -> Computer -> Laptop.
 * Display behavior from all levels.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Device {
    void powerOn() {
        System.out.println("Device is powered on.");
    }
}

class Computer extends Device {
    void boot() {
        System.out.println("Computer is booting.");
    }
}

class Laptop extends Computer {
    void fold() {
        System.out.println("Laptop can be folded.");
    }
}

public class DeviceChain {
    public static void main(String[] args) {
        Laptop laptop = new Laptop();
        laptop.powerOn(); // level 1
        laptop.boot();    // level 2
        laptop.fold();    // level 3
    }
}
