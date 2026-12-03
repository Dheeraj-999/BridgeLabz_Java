/*
 * Object Modeling and Relations
 * Problem: Hospital and Doctors (Association)
 * Model a Hospital associated with Doctors. Doctors can work with hospitals,
 * demonstrating association between objects.
 *
 * Author: Dheeraj Buchha
 * Date: 05-10-2026
 */

import java.util.ArrayList;

class Doctor {
    String name;
    String specialization;

    Doctor(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    void display() {
        System.out.println("Dr. " + name + " - " + specialization);
    }
}

class Hospital {
    String hospitalName;
    ArrayList<Doctor> doctors = new ArrayList<>(); // associated doctors

    Hospital(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    void addDoctor(Doctor doctor) {
        doctors.add(doctor); // associate doctor with hospital
    }

    /* Display hospital and associated doctors */
    void display() {
        System.out.println("Hospital: " + hospitalName);
        for (Doctor d : doctors) {
            d.display();
        }
    }
}

public class HospitalDoctors {
    public static void main(String[] args) {
        Doctor d1 = new Doctor("Mehta", "Cardiology");
        Doctor d2 = new Doctor("Sharma", "Neurology");

        Hospital hospital = new Hospital("City Hospital");
        hospital.addDoctor(d1);
        hospital.addDoctor(d2);

        hospital.display();
    }
}
