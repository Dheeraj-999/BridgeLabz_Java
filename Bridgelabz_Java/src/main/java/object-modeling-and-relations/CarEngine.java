/*
 * Object Modeling and Relations
 * Problem: Car and Engine (Composition)
 * Model a Car that contains an Engine. The Engine is created as part of the Car,
 * demonstrating composition.
 *
 * Author: Dheeraj Buchha
 * Date: 05-10-2026
 */

class Engine {
    String type;
    int horsepower;

    Engine(String type, int horsepower) {
        this.type = type;
        this.horsepower = horsepower;
    }

    void display() {
        System.out.println("Engine Type: " + type + ", HP: " + horsepower);
    }
}

class Car {
    String model;
    Engine engine; // composition - engine belongs to car

    Car(String model, String engineType, int horsepower) {
        this.model = model;
        this.engine = new Engine(engineType, horsepower); // created with car
    }

    /* Display car and engine details */
    void display() {
        System.out.println("Car Model: " + model);
        engine.display();
    }
}

public class CarEngine {
    public static void main(String[] args) {
        Car car = new Car("Toyota Corolla", "Petrol", 130);
        car.display();
    }
}
