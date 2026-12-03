/*
 * Java Classes and Objects, Level 1
 * Program to Display Car Details
 * Problem Statement: Write a program to create a Car class with attributes
 * brand, model, and year. Add a method to display car details.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

public class Car {
    String brand; // car brand name
    String model; // car model name
    int year;     // manufacturing year

    // Method to display car information
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }

    /* Create a car object, assign values, and display details */
    public static void main(String[] args) {
        Car car = new Car(); // create Car object

        car.brand = "Toyota";
        car.model = "Corolla";
        car.year = 2024;

        car.displayDetails();
    }
}
