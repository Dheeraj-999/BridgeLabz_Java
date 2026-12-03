/*
 * Problem: Find Longest Line in a File
 * Read a file and print the longest line.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.FileReader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LongestLineInFile {
    public static void main(String[] args) {
        String path = "example.txt";
        String longest = "";
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.length() > longest.length()) {
                    longest = line; // update longest line
                }
            }
            System.out.println("Longest line: " + longest);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
