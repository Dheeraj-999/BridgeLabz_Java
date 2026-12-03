/*
 * Problem: Read Integer from Console
 * Read an integer from console using InputStreamReader and display it.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.InputStreamReader.java;

import java.io.*;

public class ReadIntegerInput {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter an integer: ");
        int num = Integer.parseInt(br.readLine()); // parse integer input
        System.out.println("You entered: " + num);
    }
}
