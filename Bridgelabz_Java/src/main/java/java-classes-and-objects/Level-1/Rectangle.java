/*
 * Java Classes and Objects, Level 1
 * Program to Compute Area and Perimeter of a Rectangle
 * Problem Statement: Write a program to create a Rectangle class with attributes
 * length and width. Add methods to calculate and display the area and perimeter.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

public class Rectangle {
    double length; // length of the rectangle
    double width;  // width of the rectangle

    // Method to calculate area
    double calculateArea() {
        return length * width;
    }

    // Method to calculate perimeter
    double calculatePerimeter() {
        return 2 * (length + width);
    }

    /* Display rectangle details including area and perimeter */
    void displayDetails() {
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());
    }

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(); // create Rectangle object

        rectangle.length = 10;
        rectangle.width = 5;

        rectangle.displayDetails(); // show computed values
    }
}
