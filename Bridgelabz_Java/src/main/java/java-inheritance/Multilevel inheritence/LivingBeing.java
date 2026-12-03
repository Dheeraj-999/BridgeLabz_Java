/*
 * Java Inheritance - Multilevel Inheritance
 * Problem: LivingBeing, Animal, and Dog
 * Create a multilevel inheritance chain: LivingBeing -> Animal -> Dog.
 * Each level adds specific behavior.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class LivingBeingBase {
    void breathe() {
        System.out.println("Living being is breathing."); // base behavior
    }
}

class Animal extends LivingBeingBase {
    void eat() {
        System.out.println("Animal is eating.");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking.");
    }
}

public class LivingBeing {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.breathe(); // from LivingBeingBase
        dog.eat();     // from Animal
        dog.bark();    // from Dog
    }
}
