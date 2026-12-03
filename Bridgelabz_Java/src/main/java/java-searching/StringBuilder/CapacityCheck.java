/*
 * Problem: StringBuilder Capacity and Length
 * Show capacity and length behavior of StringBuilder.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuilder;

public class CapacityCheck {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        System.out.println("Default capacity: " + sb.capacity());
        sb.append("Java StringBuilder");
        System.out.println("Length: " + sb.length());
        System.out.println("Capacity: " + sb.capacity());
    }
}
