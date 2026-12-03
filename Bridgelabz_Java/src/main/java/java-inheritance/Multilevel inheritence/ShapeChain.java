/*
 * Java Inheritance - Multilevel Inheritance
 * Problem: Shape, Polygon, and Triangle
 * Create a multilevel chain Shape -> Polygon -> Triangle.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Shape {
    String color;

    Shape(String color) {
        this.color = color;
    }
}

class Polygon extends Shape {
    int sides;

    Polygon(String color, int sides) {
        super(color);
        this.sides = sides;
    }
}

class Triangle extends Polygon {
    double base;
    double height;

    Triangle(String color, double base, double height) {
        super(color, 3);
        this.base = base;
        this.height = height;
    }

    /* Calculate and display triangle area */
    void display() {
        System.out.println("Color: " + color);
        System.out.println("Sides: " + sides);
        System.out.println("Area: " + (0.5 * base * height));
    }
}

public class ShapeChain {
    public static void main(String[] args) {
        Triangle t = new Triangle("Green", 10, 5);
        t.display();
    }
}
