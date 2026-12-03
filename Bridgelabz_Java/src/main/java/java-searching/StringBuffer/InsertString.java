/*
 * Problem: Insert String Using StringBuffer
 * Insert a substring at a given position in StringBuffer.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuffer;

public class InsertString {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("HelloWorld");
        sb.insert(5, " "); // insert space at index 5
        System.out.println("Result: " + sb.toString());
    }
}
