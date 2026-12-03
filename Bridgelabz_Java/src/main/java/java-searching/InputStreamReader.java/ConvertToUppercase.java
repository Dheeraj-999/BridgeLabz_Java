/*
 * Problem: Convert Console Input to Uppercase
 * Read text from console and print it in uppercase.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.InputStreamReader.java;

import java.io.*;

public class ConvertToUppercase {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter text: ");
        String text = br.readLine();
        System.out.println("Uppercase: " + text.toUpperCase()); // convert to uppercase
    }
}
