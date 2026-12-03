/*
 * Object Modeling and Relations
 * Problem: School and Students (Aggregation)
 * Model a School that has multiple Students. Students can exist independently
 * of the School, demonstrating aggregation.
 *
 * Author: Dheeraj Buchha
 * Date: 05-10-2026
 */

import java.util.ArrayList;

class Student {
    String name;
    int rollNo;

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    // Display student details
    void display() {
        System.out.println("Student: " + name + ", Roll No: " + rollNo);
    }
}

class School {
    String schoolName;
    ArrayList<Student> students = new ArrayList<>(); // aggregation - students exist independently

    School(String schoolName) {
        this.schoolName = schoolName;
    }

    void addStudent(Student student) {
        students.add(student); // add existing student object
    }

    /* Display school and its students */
    void displaySchool() {
        System.out.println("School: " + schoolName);
        for (Student s : students) {
            s.display();
        }
    }
}

public class SchoolStudents {
    public static void main(String[] args) {
        Student s1 = new Student("Dheeraj", 1);
        Student s2 = new Student("Rahul", 2);

        School school = new School("Green Valley School");
        school.addStudent(s1);
        school.addStudent(s2);

        school.displaySchool(); // show aggregation relationship
    }
}
