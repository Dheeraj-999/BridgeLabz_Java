/*
 * Java Inheritance - Hierarchical Inheritance
 * Problem: Staff, Doctor, and Nurse
 * Create a Staff base class with Doctor and Nurse subclasses.
 * Each subclass shows role-specific information.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Staff {
    String name;
    int staffId;

    Staff(String name, int staffId) {
        this.name = name;
        this.staffId = staffId;
    }

    void displayStaff() {
        System.out.println("Name: " + name + ", Staff ID: " + staffId);
    }
}

class Doctor extends Staff {
    String specialization;

    Doctor(String name, int staffId, String specialization) {
        super(name, staffId);
        this.specialization = specialization;
    }

    /* Display doctor details */
    void display() {
        displayStaff();
        System.out.println("Role: Doctor, Specialization: " + specialization);
    }
}

class Nurse extends Staff {
    String shift;

    Nurse(String name, int staffId, String shift) {
        super(name, staffId);
        this.shift = shift;
    }

    /* Display nurse details */
    void display() {
        displayStaff();
        System.out.println("Role: Nurse, Shift: " + shift);
    }
}

public class StaffMembers {
    public static void main(String[] args) {
        Doctor doctor = new Doctor("Dr. Mehta", 1, "Cardiology");
        Nurse nurse = new Nurse("Anita", 2, "Night");

        doctor.display();
        System.out.println();
        nurse.display();
    }
}
