/*
 * Java Constructors - Access Modifiers
 * Problem: Student Record Management
 * Create a Student class with public rollNumber, protected name, and private cgpa.
 * Use getter/setter for cgpa and demonstrate access through a subclass.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Student {
    public int rollNumber;    // accessible everywhere
    protected String name;    // accessible in subclass
    private double cgpa;      // accessible only via methods

    // Setter for private cgpa
    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    // Getter for private cgpa
    public double getCgpa() {
        return cgpa;
    }
}

class PostgraduateStudent extends Student {
    String specialization;

    /* Display details using inherited and own members */
    void display() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name); // protected accessible in subclass
        System.out.println("CGPA: " + getCgpa());
        System.out.println("Specialization: " + specialization);
    }
}

public class StudentRecord {
    public static void main(String[] args) {
        PostgraduateStudent pg = new PostgraduateStudent();

        pg.rollNumber = 101;
        pg.name = "Dheeraj";
        pg.setCgpa(8.5);
        pg.specialization = "Computer Science";

        pg.display(); // show student record
    }
}
