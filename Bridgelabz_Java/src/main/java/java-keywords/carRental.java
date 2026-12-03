/*
 * Java Keywords - static, final, this, instanceof
 * Problem: Car Rental System
 * Create a Car class using static for company name, final for registration number,
 * this in constructor, and instanceof before displaying details.
 *
 * Author: Dheeraj Buchha
 * Date: 30-09-2026
 */

class Car {
    static String companyName = "QuickRent"; // shared company name
    static int totalCars = 0;

    String model;
    final String registrationNumber; // final unique identifier

    Car(String model, String registrationNumber) {
        this.model = model;                         // this for clarity
        this.registrationNumber = registrationNumber;
        totalCars++;
    }

    // Static method to display total cars
    static void displayTotalCars() {
        System.out.println("Total Cars: " + totalCars);
    }

    /* Display car details */
    void display() {
        System.out.println("Company: " + companyName);
        System.out.println("Model: " + model);
        System.out.println("Registration: " + registrationNumber);
    }

    public static void main(String[] args) {
        Car c1 = new Car("Swift", "RJ14AB1234");
        Car c2 = new Car("Innova", "RJ14CD5678");

        if (c1 instanceof Car) {
            c1.display();
        }
        System.out.println();
        if (c2 instanceof Car) {
            c2.display();
        }
        System.out.println();
        Car.displayTotalCars();
    }
}
