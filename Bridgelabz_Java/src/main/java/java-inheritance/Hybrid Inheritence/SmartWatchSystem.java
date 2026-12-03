/*
 * Java Inheritance - Hybrid Inheritance
 * Problem: Smart Watch System
 * Create a Gadget superclass, a Trackable interface, and a SmartWatch class
 * that extends Gadget and implements Trackable. Demonstrates hybrid inheritance.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

interface Trackable {
    void trackSteps(); // tracking behavior
}

class Gadget {
    String brand;

    Gadget(String brand) {
        this.brand = brand;
    }

    void showTime() {
        System.out.println(brand + " watch is showing time.");
    }
}

class SmartWatch extends Gadget implements Trackable {
    SmartWatch(String brand) {
        super(brand);
    }

    // Implement tracking behavior
    public void trackSteps() {
        System.out.println(brand + " watch is tracking steps.");
    }
}

public class SmartWatchSystem {
    public static void main(String[] args) {
        SmartWatch watch = new SmartWatch("Fitbit");
        watch.showTime();
        watch.trackSteps();
    }
}
