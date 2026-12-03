/*
 * Java Inheritance - Hybrid Inheritance
 * Problem: Person as Student and Worker
 * Create a Person class, a Worker interface, and a StudentWorker class that
 * extends Person and implements Worker. Demonstrates hybrid inheritance.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

interface Worker {
    void doWork(); // work behavior
}

class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    void showName() {
        System.out.println("Name: " + name);
    }
}

class StudentWorker extends Person implements Worker {
    String course;

    StudentWorker(String name, String course) {
        super(name);
        this.course = course;
    }

    // Implement worker behavior
    public void doWork() {
        System.out.println(name + " is working part-time.");
    }

    /* Display student worker details */
    void display() {
        showName();
        System.out.println("Course: " + course);
    }
}

public class PersonWorker {
    public static void main(String[] args) {
        StudentWorker sw = new StudentWorker("Dheeraj", "Java");
        sw.display();
        sw.doWork();
    }
}
