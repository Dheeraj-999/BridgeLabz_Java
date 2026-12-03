/*
 * Java Inheritance - Single Inheritance
 * Problem: Animal and Dog
 * Create an Animal class and a Dog class that inherits from Animal.
 * Demonstrate method inheritance and adding child-specific behavior.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    // Parent class method
    void eat() {
        System.out.println(name + " is eating.");
    }
}

class Dog extends Animal {
    String breed;

    Dog(String name, String breed) {
        super(name); // initialize parent
        this.breed = breed;
    }

    // Child-specific method
    void bark() {
        System.out.println(name + " the " + breed + " is barking.");
    }
}

public class AnimalDog {
    public static void main(String[] args) {
        Dog dog = new Dog("Buddy", "Labrador");
        dog.eat();  // inherited method
        dog.bark(); // child method
    }
}
