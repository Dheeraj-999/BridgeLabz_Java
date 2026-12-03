/*
 * Problem: Append Strings Using StringBuilder
 * Append multiple strings using StringBuilder and display the result.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuilder;

public class AppendStrings {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        sb.append("Hello"); // append text
        sb.append(" ");
        sb.append("World");
        System.out.println("Result: " + sb.toString());
    }
}
