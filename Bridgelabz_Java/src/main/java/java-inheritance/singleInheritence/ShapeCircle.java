/*
 * Java Inheritance - Single Inheritance
 * Problem: Shape and Circle
 * Create a Shape class with color attribute and a Circle class extending it.
 * Calculate and display the area of the circle.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Shape {
    String color;

    Shape(String color) {
        this.color = color;
    }

    void displayColor() {
        System.out.println("Color: " + color);
    }
}

class Circle extends Shape {
    double radius;

    Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    // Calculate area of circle
    double area() {
        return Math.PI * radius * radius;
    }

    /* Display circle details */
    void display() {
        displayColor();
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + area());
    }
}

public class ShapeCircle {
    public static void main(String[] args) {
        Circle circle = new Circle("Red", 5);
        circle.display();
    }
}
