/*
 * Problem: charAt and setCharAt in StringBuilder
 * Read and modify characters in a StringBuilder.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuilder;

public class CharAtSetCharAt {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("Char at 1: " + sb.charAt(1));
        sb.setCharAt(1, 'a'); // modify character
        System.out.println("Result: " + sb.toString());
    }
}
