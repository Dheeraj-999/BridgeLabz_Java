/*
 * Java Classes and Objects, Level 2
 * Program to Calculate Simple Interest
 * Problem Statement: Create a SimpleInterest class with attributes principal,
 * rate, and time. Add a method to calculate and display simple interest.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

class SimpleInterest {
    double principal; // principal amount
    double rate;      // rate of interest
    double time;      // time in years

    // Method to calculate simple interest
    double calculateInterest() {
        return (principal * rate * time) / 100; // SI formula
    }

    /* Display simple interest details */
    void displayDetails() {
        System.out.println("Principal: " + principal);
        System.out.println("Rate: " + rate);
        System.out.println("Time: " + time);
        System.out.println("Simple Interest: " + calculateInterest());
    }

    public static void main(String[] args) {
        SimpleInterest si = new SimpleInterest(); // create object

        si.principal = 10000;
        si.rate = 5;
        si.time = 2;

        si.displayDetails();
    }
}
