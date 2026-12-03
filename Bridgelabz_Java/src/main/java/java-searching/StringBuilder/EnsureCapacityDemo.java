/*
 * Problem: ensureCapacity in StringBuilder
 * Increase StringBuilder capacity using ensureCapacity.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuilder;

public class EnsureCapacityDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        System.out.println("Before: " + sb.capacity());
        sb.ensureCapacity(50); // request minimum capacity
        System.out.println("After: " + sb.capacity());
    }
}
