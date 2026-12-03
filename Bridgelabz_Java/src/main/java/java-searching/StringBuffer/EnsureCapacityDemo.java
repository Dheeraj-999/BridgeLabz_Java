/*
 * Problem: ensureCapacity in StringBuffer
 * Demonstrate ensureCapacity to increase StringBuffer capacity.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuffer;

public class EnsureCapacityDemo {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        System.out.println("Before: " + sb.capacity());
        sb.ensureCapacity(50); // ensure minimum capacity
        System.out.println("After: " + sb.capacity());
    }
}
