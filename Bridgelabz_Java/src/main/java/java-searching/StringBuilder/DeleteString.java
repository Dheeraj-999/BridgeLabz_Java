/*
 * Problem: Delete Substring Using StringBuilder
 * Delete characters from a StringBuilder.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuilder;

public class DeleteString {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello World");
        sb.delete(5, 6); // remove space
        System.out.println("Result: " + sb.toString());
    }
}
