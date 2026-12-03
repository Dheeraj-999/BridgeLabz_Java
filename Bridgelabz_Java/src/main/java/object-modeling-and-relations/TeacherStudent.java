/*
 * Object Modeling and Relations
 * Problem: Teacher and Student (Association)
 * Model a Teacher associated with multiple Students. A teacher can teach many
 * students, demonstrating association.
 *
 * Author: Dheeraj Buchha
 * Date: 05-10-2026
 */

import java.util.ArrayList;

class Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Student: " + name);
    }
}

class Teacher {
    String teacherName;
    ArrayList<Student> students = new ArrayList<>(); // association

    Teacher(String teacherName) {
        this.teacherName = teacherName;
    }

    void addStudent(Student student) {
        students.add(student); // associate student
    }

    /* Display teacher and associated students */
    void display() {
        System.out.println("Teacher: " + teacherName);
        for (Student s : students) {
            s.display();
        }
    }
}

public class TeacherStudent {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Mr. Sharma");
        teacher.addStudent(new Student("Dheeraj"));
        teacher.addStudent(new Student("Rahul"));

        teacher.display();
    }
}
