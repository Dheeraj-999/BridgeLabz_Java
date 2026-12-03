/*
 * Problem: Replace Substring Using StringBuffer
 * Replace a portion of a StringBuffer with another string.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.StringBuffer;

public class ReplaceString {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello World");
        sb.replace(6, 11, "Java"); // replace World with Java
        System.out.println("Result: " + sb.toString());
    }
}
