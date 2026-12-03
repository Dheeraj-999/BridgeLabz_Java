/*
 * Java Constructors - Instance, Class Variables, Methods
 * Problem: Circle with Counter
 * Create a Circle class with instance variable radius and static variable count.
 * Use instance method to calculate area and class method to show how many circles created.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Circle {
    double radius;         // instance variable
    static int count = 0;  // class variable tracks created objects

    Circle(double radius) {
        this.radius = radius;
        count++; // increment for each circle
    }

    // Instance method calculates area
    double area() {
        return Math.PI * radius * radius;
    }

    // Class method displays total circles
    static void showCount() {
        System.out.println("Total circles created: " + count);
    }

    public static void main(String[] args) {
        Circle c1 = new Circle(5);
        Circle c2 = new Circle(7);

        System.out.println("Area c1: " + c1.area());
        System.out.println("Area c2: " + c2.area());
        Circle.showCount(); // show class-level count
    }
}
