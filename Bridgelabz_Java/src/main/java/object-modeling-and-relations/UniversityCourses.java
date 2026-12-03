/*
 * Object Modeling and Relations
 * Problem: University and Courses (Composition)
 * Model a University that owns Courses. Courses are created within the university
 * and represent a strong composition relationship.
 *
 * Author: Dheeraj Buchha
 * Date: 05-10-2026
 */

import java.util.ArrayList;

class Course {
    String courseName;
    int credits;

    Course(String courseName, int credits) {
        this.courseName = courseName;
        this.credits = credits;
    }

    void display() {
        System.out.println("Course: " + courseName + ", Credits: " + credits);
    }
}

class University {
    String universityName;
    ArrayList<Course> courses = new ArrayList<>(); // composition - courses tied to university

    University(String universityName) {
        this.universityName = universityName;
    }

    // Create and add course within university
    void addCourse(String courseName, int credits) {
        courses.add(new Course(courseName, credits));
    }

    /* Display university courses */
    void display() {
        System.out.println("University: " + universityName);
        for (Course c : courses) {
            c.display();
        }
    }
}

public class UniversityCourses {
    public static void main(String[] args) {
        University uni = new University("SRM University");
        uni.addCourse("Java Programming", 4);
        uni.addCourse("Data Structures", 3);

        uni.display();
    }
}
