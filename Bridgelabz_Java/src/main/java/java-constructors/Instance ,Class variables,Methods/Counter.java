/*
 * Java Constructors - Instance, Class Variables, Methods
 * Problem: Object Counter
 * Create a Counter class that uses a static variable to keep track of how many
 * objects have been created. Display the count after creating multiple objects.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Counter {
    static int objectCount = 0; // class variable shared across all objects
    int instanceId;             // instance variable

    Counter() {
        objectCount++;          // increment on object creation
        instanceId = objectCount;
    }

    // Instance method to show this object's id
    void showId() {
        System.out.println("Instance ID: " + instanceId);
    }

    // Class method to show total objects
    static void showCount() {
        System.out.println("Total objects created: " + objectCount);
    }

    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        c1.showId();
        c2.showId();
        c3.showId();
        Counter.showCount(); // display total count
    }
}
