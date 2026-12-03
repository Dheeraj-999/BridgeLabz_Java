/*
 * OOP - Encapsulation, Polymorphism, Abstraction, Interfaces
 * Problem: Online Course Platform
 * Create an abstract class Course with fields and abstract method getCertificate().
 * Extend into VideoCourse and LiveCourse. Use an interface Enrollable with
 * enroll() and unenroll(). Demonstrate polymorphism and encapsulation.
 *
 * Author: Dheeraj Buchha
 * Date: 04-10-2026
 */

interface Enrollable {
    void enroll();   // enroll in course
    void unenroll(); // unenroll from course
}

abstract class Course {
    private String courseName; // encapsulated fields
    private double fee;

    Course(String courseName, double fee) {
        this.courseName = courseName;
        this.fee = fee;
    }

    public String getCourseName() { return courseName; }
    public double getFee() { return fee; }

    // Abstract method implemented by subclasses
    abstract void getCertificate();
}

class VideoCourse extends Course implements Enrollable {
    VideoCourse(String courseName, double fee) {
        super(courseName, fee);
    }

    @Override
    void getCertificate() {
        System.out.println("Certificate issued for video course: " + getCourseName());
    }

    public void enroll() { System.out.println("Enrolled in " + getCourseName()); }
    public void unenroll() { System.out.println("Unenrolled from " + getCourseName()); }
}

class LiveCourse extends Course implements Enrollable {
    LiveCourse(String courseName, double fee) {
        super(courseName, fee);
    }

    @Override
    void getCertificate() {
        System.out.println("Certificate issued for live course: " + getCourseName());
    }

    public void enroll() { System.out.println("Enrolled in live course: " + getCourseName()); }
    public void unenroll() { System.out.println("Unenrolled from live course: " + getCourseName()); }
}

public class OnlineCoursePlatform {
    public static void main(String[] args) {
        // Polymorphism: Course reference holding different subclass objects
        Course c1 = new VideoCourse("Java Basics", 1999);
        Course c2 = new LiveCourse("DSA Live", 2999);

        ((Enrollable) c1).enroll();
        c1.getCertificate();
        System.out.println();
        ((Enrollable) c2).enroll();
        c2.getCertificate();
    }
}
