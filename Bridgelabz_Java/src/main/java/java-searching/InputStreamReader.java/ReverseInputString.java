/*
 * Problem: Reverse Console Input String
 * Read a string from console and print its reverse.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.InputStreamReader.java;

import java.io.*;

public class ReverseInputString {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter text: ");
        String text = br.readLine();
        String reversed = new StringBuilder(text).reverse().toString(); // reverse string
        System.out.println("Reversed: " + reversed);
    }
}
