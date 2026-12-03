/*
 * Problem: Append Strings Using StringBuffer
 * Append multiple strings using StringBuffer and display the result.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuffer;

public class AppendStrings {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        sb.append("Hello"); // append first
        sb.append(" ");
        sb.append("World"); // append second
        System.out.println("Result: " + sb.toString());
    }
}
