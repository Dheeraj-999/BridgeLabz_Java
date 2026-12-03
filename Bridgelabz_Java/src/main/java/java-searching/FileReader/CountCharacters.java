/*
 * Problem: Count Characters in a File
 * Read a file and count total number of characters.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.FileReader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CountCharacters {
    // Count characters in a file
    public static void main(String[] args) {
        String path = "example.txt";
        int chars = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            int ch;
            while ((ch = br.read()) != -1) { // read character by character
                chars++;
            }
            System.out.println("Total characters: " + chars);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
