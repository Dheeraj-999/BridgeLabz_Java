/*
 * Problem: Check StringBuffer Capacity
 * Demonstrate capacity and length methods of StringBuffer.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuffer;

public class CapacityCheck {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        System.out.println("Default capacity: " + sb.capacity()); // default 16
        sb.append("Hello Java Programming");
        System.out.println("Length: " + sb.length());
        System.out.println("Capacity: " + sb.capacity());
    }
}
