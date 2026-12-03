/*
 * Java Keywords - static, final, this, instanceof
 * Problem: Student System
 * Create a Student class using static for university name, final for roll number,
 * this for constructor initialization, and instanceof before displaying details.
 *
 * Author: Dheeraj Buchha
 * Date: 30-09-2026
 */

class Student {
    static String universityName = "SRM University"; // shared across all students
    static int totalStudents = 0;

    String name;
    final int rollNumber; // cannot be changed once assigned

    Student(String name, int rollNumber) {
        this.name = name;             // use this to resolve ambiguity
        this.rollNumber = rollNumber;
        totalStudents++;
    }

    // Static method to display total students
    static void displayTotalStudents() {
        System.out.println("Total Students: " + totalStudents);
    }

    /* Display student details */
    void display() {
        System.out.println("University: " + universityName);
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Dheeraj", 101);
        Student s2 = new Student("Rahul", 102);

        // Use instanceof before displaying
        if (s1 instanceof Student) {
            s1.display();
        }
        System.out.println();
        if (s2 instanceof Student) {
            s2.display();
        }
        System.out.println();
        Student.displayTotalStudents();
    }
}
