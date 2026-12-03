/*
 * Problem: Find Missing Number
 * Given an array containing n distinct numbers from 0 to n, find the missing number.
 * Use a linear search/sum approach.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.ChallengeProblems;

public class MissingNumber {
    // Find missing number using sum formula
    public static int findMissing(int[] arr, int n) {
        int expected = n * (n + 1) / 2;
        int actual = 0;
        for (int num : arr) { // linear scan to compute sum
            actual += num;
        }
        return expected - actual;
    }

    public static void main(String[] args) {
        int[] arr = {3, 0, 1};
        System.out.println("Missing: " + findMissing(arr, 3));
    }
}
