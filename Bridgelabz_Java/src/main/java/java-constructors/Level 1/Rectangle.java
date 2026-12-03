/*
 * Java Constructors, Level 1
 * Create a Rectangle class with attributes length and width.
 * Provide default and parameterized constructors and a method to calculate area.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Rectangle {
    double length;
    double width;

    // Default constructor sets default dimensions
    Rectangle() {
        this.length = 1;
        this.width = 1;
    }

    // Parameterized constructor
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Method to calculate area
    double area() {
        return length * width;
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(); // default
        Rectangle r2 = new Rectangle(10, 5); // parameterized

        /* Display areas of both rectangles */
        System.out.println("Default Rectangle Area: " + r1.area());
        System.out.println("Rectangle Area: " + r2.area());
    }
}
