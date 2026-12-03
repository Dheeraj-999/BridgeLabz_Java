/*
 * Problem: Read User Input Using InputStreamReader
 * Read a line of text from console using InputStreamReader and BufferedReader.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.InputStreamReader.java;

import java.io.*;

public class ReadUserInput {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter your name: ");
        String name = br.readLine(); // read user input
        System.out.println("Hello, " + name);
    }
}
