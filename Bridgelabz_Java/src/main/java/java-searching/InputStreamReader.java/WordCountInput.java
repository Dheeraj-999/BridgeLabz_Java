/*
 * Problem: Count Words from Console Input
 * Read a line from console and count the number of words.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.InputStreamReader.java;

import java.io.*;

public class WordCountInput {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter text: ");
        String text = br.readLine().trim();
        int count = text.isEmpty() ? 0 : text.split("\\s+").length; // count words
        System.out.println("Word count: " + count);
    }
}
