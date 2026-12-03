/*
 * Problem: Count Vowels from Console Input
 * Read a string from console and count vowels using InputStreamReader.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.InputStreamReader.java;

import java.io.*;

public class CountVowelsFromInput {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter text: ");
        String text = br.readLine().toLowerCase();
        int count = 0;
        for (char c : text.toCharArray()) {
            if ("aeiou".indexOf(c) != -1) count++; // count vowel
        }
        System.out.println("Vowels: " + count);
    }
}
