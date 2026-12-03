/*
 * Problem: Insert String Using StringBuilder
 * Insert a string at a specific index using StringBuilder.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuilder;

public class InsertString {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("HelloWorld");
        sb.insert(5, " "); // insert space
        System.out.println("Result: " + sb.toString());
    }
}
