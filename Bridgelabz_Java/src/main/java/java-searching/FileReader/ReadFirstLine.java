/*
 * Problem: Read First Line from File
 * Read and display the first line from a text file using BufferedReader.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.FileReader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFirstLine {
    // Read the first line of a file
    public static void main(String[] args) {
        String path = "example.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line = br.readLine(); // read first line
            System.out.println("First line: " + line);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
