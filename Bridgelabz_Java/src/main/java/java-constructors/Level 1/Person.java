/*
 * Java Constructors, Level 1
 * Create a Person class with attributes name and age.
 * Provide a default constructor and a parameterized constructor. Also add a copy constructor.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Person {
    String name;
    int age;

    // Default constructor
    Person() {
        this.name = "Unknown";
        this.age = 0;
    }

    // Parameterized constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Copy constructor - copies values from another Person object
    Person(Person other) {
        this.name = other.name;
        this.age = other.age;
    }

    /* Display person details */
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        Person p1 = new Person("Dheeraj", 22);
        Person p2 = new Person(p1); // copy constructor

        p1.display();
        p2.display(); // displays copied values
    }
}
