/*
 * Problem: Delete Substring Using StringBuffer
 * Delete a portion of string from a StringBuffer.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuffer;

public class DeleteString {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello World");
        sb.delete(5, 6); // delete space
        System.out.println("Result: " + sb.toString());
    }
}
