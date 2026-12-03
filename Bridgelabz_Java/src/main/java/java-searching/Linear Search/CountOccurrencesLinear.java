/*
 * Problem: Count Occurrences Using Linear Search
 * Count how many times a target appears in an array.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.Linear Search;

public class CountOccurrencesLinear {
    // Count occurrences by scanning array
    public static int count(int[] arr, int target) {
        int c = 0;
        for (int num : arr) {
            if (num == target) c++; // increment on match
        }
        return c;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 2, 5};
        System.out.println("Count: " + count(arr, 2));
    }
}
