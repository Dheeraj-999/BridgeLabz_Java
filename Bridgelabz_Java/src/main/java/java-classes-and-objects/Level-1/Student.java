/*
 * Java Classes and Objects, Level 1
 * Program to Display Student Details
 * Problem Statement: Write a program to create a Student class with attributes
 * name, rollNumber, and marks. Add a method to display student details and grade.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

public class Student {
    String name;      // student name
    int rollNumber;   // roll number
    double marks;     // marks obtained

    // Method to calculate grade based on marks
    String calculateGrade() {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 50) {
            return "C";
        }
        return "D"; // default grade
    }

    /* Display all student details and calculated grade */
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
    }

    public static void main(String[] args) {
        Student student = new Student(); // create Student object

        student.name = "Dheeraj";
        student.rollNumber = 101;
        student.marks = 88.5;

        student.displayDetails(); // print student report
    }
}
