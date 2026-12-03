/*
 * Java Constructors, Level 1
 * Create a Student class with attributes name, rollNumber, and grade.
 * Provide both default and parameterized constructors to initialize the object.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Student {
    String name;
    int rollNumber;
    char grade;

    // Default constructor
    Student() {
        this.name = "Unknown";
        this.rollNumber = 0;
        this.grade = 'N';
    }

    // Parameterized constructor
    Student(String name, int rollNumber, char grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
    }

    /* Display student details */
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Grade: " + grade);
        System.out.println();
    }

    public static void main(String[] args) {
        Student s1 = new Student(); // uses default constructor
        Student s2 = new Student("Dheeraj", 101, 'A'); // uses parameterized constructor

        s1.display();
        s2.display();
    }
}
