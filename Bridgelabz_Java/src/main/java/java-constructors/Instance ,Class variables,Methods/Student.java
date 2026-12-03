/*
 * Java Constructors - Instance, Class Variables, Methods
 * Problem: Student Course Enrollment
 * Create a Student class with instance variables name and rollNo, and a class variable
 * schoolName. Add instance method to display details and class method to change school name.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Student {
    String name;                 // instance variable
    int rollNo;                  // instance variable
    static String schoolName = "ABC School"; // class variable shared by all

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    // Instance method displays object-specific details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("School: " + schoolName);
    }

    // Class method changes shared school name
    static void changeSchoolName(String newName) {
        schoolName = newName;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Dheeraj", 1);
        Student s2 = new Student("Rahul", 2);

        s1.displayDetails();
        System.out.println();

        /* Change class variable - affects all instances */
        Student.changeSchoolName("XYZ School");
        s2.displayDetails();
    }
}
