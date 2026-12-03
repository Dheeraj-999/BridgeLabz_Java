/*
 * Problem: Count Words in a File
 * Read a text file and count the total number of words.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.FileReader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CountWords {
    public static void main(String[] args) {
        String path = "example.txt";
        int words = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    words += line.trim().split("\\s+").length; // count words in line
                }
            }
            System.out.println("Total words: " + words);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
