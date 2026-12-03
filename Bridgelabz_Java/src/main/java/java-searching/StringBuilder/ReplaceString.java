/*
 * Problem: Replace Substring Using StringBuilder
 * Replace part of a StringBuilder with another string.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuilder;

public class ReplaceString {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello World");
        sb.replace(6, 11, "Java"); // replace text
        System.out.println("Result: " + sb.toString());
    }
}
