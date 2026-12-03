/*
 * Problem: charAt and setCharAt in StringBuffer
 * Demonstrate reading and modifying characters in a StringBuffer.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuffer;

public class CharAtSetCharAt {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");
        System.out.println("Char at 1: " + sb.charAt(1)); // read char
        sb.setCharAt(1, 'a'); // modify char
        System.out.println("After change: " + sb.toString());
    }
}
