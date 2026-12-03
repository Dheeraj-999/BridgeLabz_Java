/*
 * Java Inheritance - Hierarchical Inheritance
 * Problem: Employee, Developer, and Tester
 * Create an Employee base class and Developer/Tester subclasses with role-specific behavior.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void displayBasic() {
        System.out.println("Name: " + name + ", ID: " + id);
    }
}

class Developer extends Employee {
    String programmingLanguage;

    Developer(String name, int id, String programmingLanguage) {
        super(name, id);
        this.programmingLanguage = programmingLanguage;
    }

    /* Display developer role details */
    void displayRole() {
        displayBasic();
        System.out.println("Role: Developer, Language: " + programmingLanguage);
    }
}

class Tester extends Employee {
    String testingTool;

    Tester(String name, int id, String testingTool) {
        super(name, id);
        this.testingTool = testingTool;
    }

    /* Display tester role details */
    void displayRole() {
        displayBasic();
        System.out.println("Role: Tester, Tool: " + testingTool);
    }
}

public class EmployeeRoles {
    public static void main(String[] args) {
        Developer dev = new Developer("Dheeraj", 101, "Java");
        Tester tester = new Tester("Rahul", 102, "Selenium");

        dev.displayRole();
        System.out.println();
        tester.displayRole();
    }
}
