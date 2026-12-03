/*
 * Java Inheritance - Hierarchical Inheritance
 * Problem: Animal, Dog, and Cat
 * Create an Animal base class and Dog/Cat subclasses. Each subclass implements
 * its own sound method to demonstrate hierarchical inheritance.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " is eating."); // common behavior
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name);
    }

    /* Dog-specific behavior */
    void sound() {
        System.out.println(name + " says: Woof!");
    }
}

class Cat extends Animal {
    Cat(String name) {
        super(name);
    }

    /* Cat-specific behavior */
    void sound() {
        System.out.println(name + " says: Meow!");
    }
}

public class AnimalSounds {
    public static void main(String[] args) {
        Dog dog = new Dog("Buddy");
        Cat cat = new Cat("Kitty");

        dog.eat();
        dog.sound();
        System.out.println();
        cat.eat();
        cat.sound();
    }
}
