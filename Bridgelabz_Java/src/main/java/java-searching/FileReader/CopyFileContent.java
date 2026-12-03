/*
 * Problem: Copy File Content
 * Read content from one file and write it to another file.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.FileReader;

import java.io.*;

public class CopyFileContent {
    public static void main(String[] args) {
        String src = "source.txt";
        String dest = "dest.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(src));
             BufferedWriter bw = new BufferedWriter(new FileWriter(dest))) {
            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line); // write line to destination
                bw.newLine();
            }
            System.out.println("File copied successfully.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
