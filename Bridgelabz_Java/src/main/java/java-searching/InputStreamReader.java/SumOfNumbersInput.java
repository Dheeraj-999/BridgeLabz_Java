/*
 * Problem: Sum of Numbers from Console
 * Read space-separated numbers from console and print their sum.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.InputStreamReader.java;

import java.io.*;

public class SumOfNumbersInput {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter numbers separated by space: ");
        String[] parts = br.readLine().trim().split("\\s+");
        int sum = 0;
        for (String p : parts) sum += Integer.parseInt(p); // accumulate sum
        System.out.println("Sum: " + sum);
    }
}
