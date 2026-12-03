/*
 * Java Inheritance - Single Inheritance
 * Problem: Employee and Manager
 * Create an Employee class and Manager subclass. Manager inherits employee details
 * and adds a department attribute.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void displayEmployee() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    String department;

    Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    /* Display manager details */
    void displayManager() {
        displayEmployee(); // reuse parent method
        System.out.println("Department: " + department);
    }
}

public class EmployeeManager {
    public static void main(String[] args) {
        Manager mgr = new Manager("Dheeraj", 75000, "IT");
        mgr.displayManager();
    }
}
