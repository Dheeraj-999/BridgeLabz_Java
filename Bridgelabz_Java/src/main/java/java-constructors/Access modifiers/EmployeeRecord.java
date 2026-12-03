/*
 * Java Constructors - Access Modifiers
 * Problem: Employee Record
 * Create an Employee class with public empId, protected department, and private salary.
 * Provide getter/setter for salary and access through a subclass.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Employee {
    public int empId;          // public field
    protected String department; // protected field
    private double salary;     // private field

    // Setter for salary
    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Getter for salary
    public double getSalary() {
        return salary;
    }
}

class Manager extends Employee {
    String teamName;

    /* Display manager details including inherited fields */
    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + getSalary());
        System.out.println("Team: " + teamName);
    }
}

public class EmployeeRecord {
    public static void main(String[] args) {
        Manager mgr = new Manager();

        mgr.empId = 201;
        mgr.department = "Engineering";
        mgr.setSalary(75000);
        mgr.teamName = "Backend";

        mgr.display();
    }
}
