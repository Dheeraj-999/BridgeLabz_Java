/*
 * Problem: Search a Word in a File
 * Read a file and check whether a given word exists in it.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.FileReader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SearchWordInFile {
    public static void main(String[] args) {
        String path = "example.txt";
        String target = "Java";
        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.contains(target)) { // check word presence
                    found = true;
                    break;
                }
            }
            System.out.println(found ? "Word found" : "Word not found");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
