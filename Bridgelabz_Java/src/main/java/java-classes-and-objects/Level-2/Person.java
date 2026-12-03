/*
 * Java Classes and Objects, Level 2
 * Program to Display Person Details
 * Problem Statement: Create a Person class with attributes name, age, and city.
 * Add a method to check if the person is eligible to vote (age >= 18) and
 * display all details.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

class Person {
    String name; // person name
    int age;     // person age
    String city; // city name

    // Method to check voting eligibility
    boolean isEligibleToVote() {
        return age >= 18; // eligible if 18 or older
    }

    /* Display person details and voting eligibility */
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("City: " + city);
        System.out.println("Eligible to Vote: " + (isEligibleToVote() ? "Yes" : "No"));
    }

    public static void main(String[] args) {
        Person person = new Person(); // create Person object

        person.name = "Dheeraj";
        person.age = 22;
        person.city = "Jaipur";

        person.displayDetails();
    }
}
