/*
 * Problem: Read Multiple Lines Using InputStreamReader
 * Read multiple lines from console until user enters "exit".
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.InputStreamReader.java;

import java.io.*;

public class ReadMultipleLines {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter lines (type exit to stop):");
        String line;
        while (!(line = br.readLine()).equalsIgnoreCase("exit")) {
            System.out.println("You entered: " + line); // echo input
        }
    }
}
