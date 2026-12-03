/*
 * Java Constructors - Instance, Class Variables, Methods
 * Problem: Employee ID Generator
 * Create an Employee class with instance variables name and empId, and a static variable
 * idCounter. Auto-generate employee IDs using the class variable.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Employee {
    String name;              // instance variable
    int empId;                // instance variable
    static int idCounter = 1000; // class variable for generating IDs

    Employee(String name) {
        this.name = name;
        this.empId = ++idCounter; // assign unique ID
    }

    // Instance method displays employee details
    void display() {
        System.out.println("Employee ID: " + empId + ", Name: " + name);
    }

    // Class method returns next available ID info
    static int getNextId() {
        return idCounter + 1;
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Dheeraj");
        Employee e2 = new Employee("Rahul");

        e1.display();
        e2.display();
        System.out.println("Next ID will be: " + Employee.getNextId());
    }
}
