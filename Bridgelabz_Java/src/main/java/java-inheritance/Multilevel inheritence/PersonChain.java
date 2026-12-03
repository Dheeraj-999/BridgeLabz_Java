/*
 * Java Inheritance - Multilevel Inheritance
 * Problem: Person, Employee, and Manager
 * Create a multilevel chain Person -> Employee -> Manager. Display details from all levels.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

class Employee extends Person {
    int empId;

    Employee(String name, int empId) {
        super(name);
        this.empId = empId;
    }
}

class Manager extends Employee {
    String department;

    Manager(String name, int empId, String department) {
        super(name, empId);
        this.department = department;
    }

    /* Display all inherited and own details */
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Emp ID: " + empId);
        System.out.println("Department: " + department);
    }
}

public class PersonChain {
    public static void main(String[] args) {
        Manager manager = new Manager("Dheeraj", 101, "IT");
        manager.display();
    }
}
