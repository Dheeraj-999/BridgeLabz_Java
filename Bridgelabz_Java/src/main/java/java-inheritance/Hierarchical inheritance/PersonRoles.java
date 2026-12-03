/*
 * Java Inheritance - Hierarchical Inheritance
 * Problem: Person, Teacher, and Student
 * Create a Person base class with Teacher and Student subclasses showing
 * different roles through hierarchical inheritance.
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

    void displayPerson() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Teacher extends Person {
    String subject;

    Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    /* Display teacher details */
    void display() {
        displayPerson();
        System.out.println("Role: Teacher, Subject: " + subject);
    }
}

class Student extends Person {
    String grade;

    Student(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;
    }

    /* Display student details */
    void display() {
        displayPerson();
        System.out.println("Role: Student, Grade: " + grade);
    }
}

public class PersonRoles {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Mr. Sharma", 40, "Math");
        Student student = new Student("Dheeraj", 22, "A");

        teacher.display();
        System.out.println();
        student.display();
    }
}
