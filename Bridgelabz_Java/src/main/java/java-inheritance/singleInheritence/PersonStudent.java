/*
 * Java Inheritance - Single Inheritance
 * Problem: Person and Student
 * Create a Person class and a Student class extending it. Demonstrate single inheritance
 * by displaying inherited attributes along with student-specific attributes.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Student extends Person {
    int rollNumber;
    String course;

    Student(String name, int age, int rollNumber, String course) {
        super(name, age); // initialize parent fields
        this.rollNumber = rollNumber;
        this.course = course;
    }

    /* Display student details */
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Course: " + course);
    }
}

public class PersonStudent {
    public static void main(String[] args) {
        Student student = new Student("Dheeraj", 22, 101, "Java");
        student.display();
    }
}
