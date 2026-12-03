/*
 * Java Inheritance - Hierarchical Inheritance
 * Problem: Shape, Circle, and Rectangle
 * Create a Shape base class and two subclasses Circle and Rectangle.
 * Each subclass calculates its own area.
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

    /* Calculate and display circle area */
    void displayArea() {
        displayColor();
        System.out.println("Circle Area: " + (Math.PI * radius * radius));
    }
}

class Rectangle extends Shape {
    double length;
    double width;

    Rectangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    /* Calculate and display rectangle area */
    void displayArea() {
        displayColor();
        System.out.println("Rectangle Area: " + (length * width));
    }
}

public class ShapeArea {
    public static void main(String[] args) {
        Circle circle = new Circle("Red", 5);
        Rectangle rectangle = new Rectangle("Blue", 4, 6);

        circle.displayArea();
        System.out.println();
        rectangle.displayArea();
    }
}
