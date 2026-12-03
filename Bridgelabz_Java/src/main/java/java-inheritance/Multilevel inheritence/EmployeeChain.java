/*
 * Java Inheritance - Multilevel Inheritance
 * Problem: Employee, TeamLead, and ProjectManager
 * Create a multilevel chain Employee -> TeamLead -> ProjectManager.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }
}

class TeamLead extends Employee {
    int teamSize;

    TeamLead(String name, int teamSize) {
        super(name);
        this.teamSize = teamSize;
    }
}

class ProjectManager extends TeamLead {
    String projectName;

    ProjectManager(String name, int teamSize, String projectName) {
        super(name, teamSize);
        this.projectName = projectName;
    }

    /* Display project manager details */
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Team Size: " + teamSize);
        System.out.println("Project: " + projectName);
    }
}

public class EmployeeChain {
    public static void main(String[] args) {
        ProjectManager pm = new ProjectManager("Dheeraj", 8, "BridgeLabz App");
        pm.display();
    }
}
