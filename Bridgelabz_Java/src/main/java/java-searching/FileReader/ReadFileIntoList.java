/*
 * Problem: Read File Into List
 * Read all lines from a file and store them in a list.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.FileReader;

import java.io.*;
import java.util.*;

public class ReadFileIntoList {
    public static void main(String[] args) {
        String path = "example.txt";
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line); // store each line
            }
            System.out.println("Lines read: " + lines.size());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
