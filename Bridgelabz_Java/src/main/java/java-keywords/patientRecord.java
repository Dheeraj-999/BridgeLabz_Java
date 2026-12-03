/*
 * Java Keywords - static, final, this, instanceof
 * Problem: Patient Record System
 * Create a Patient class using static for hospital name, final for patient ID,
 * this in constructor, and instanceof before displaying details.
 *
 * Author: Dheeraj Buchha
 * Date: 30-09-2026
 */

class Patient {
    static String hospitalName = "Care Hospital"; // static variable
    static int totalPatients = 0;

    String name;
    int age;
    final int patientId; // final unique ID

    Patient(String name, int age, int patientId) {
        this.name = name;       // this keyword
        this.age = age;
        this.patientId = patientId;
        totalPatients++;
    }

    // Static method to get total patients
    static void getTotalPatients() {
        System.out.println("Total Patients: " + totalPatients);
    }

    /* Display patient details */
    void display() {
        System.out.println("Hospital: " + hospitalName);
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        Patient p1 = new Patient("Dheeraj", 22, 501);
        Patient p2 = new Patient("Rahul", 25, 502);

        if (p1 instanceof Patient) {
            p1.display();
        }
        System.out.println();
        if (p2 instanceof Patient) {
            p2.display();
        }
        System.out.println();
        Patient.getTotalPatients();
    }
}
