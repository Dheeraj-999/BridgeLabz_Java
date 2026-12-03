/*
 * Problem: Reverse String Using StringBuffer
 * Reverse a string using StringBuffer's reverse method.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuffer;

public class ReverseStringBuffer {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Dheeraj");
        sb.reverse(); // reverse in-place
        System.out.println("Reversed: " + sb.toString());
    }
}
