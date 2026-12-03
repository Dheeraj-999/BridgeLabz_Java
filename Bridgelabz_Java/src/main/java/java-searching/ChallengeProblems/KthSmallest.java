/*
 * Problem: Kth Smallest Element
 * Given an array and k, find the kth smallest element using simple sorting.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.ChallengeProblems;

import java.util.Arrays;

public class KthSmallest {
    // Return kth smallest element
    public static int kthSmallest(int[] arr, int k) {
        Arrays.sort(arr); // sort array
        return arr[k - 1]; // k-th element (1-based)
    }

    public static void main(String[] args) {
        int[] arr = {7, 10, 4, 3, 20, 15};
        System.out.println("3rd smallest: " + kthSmallest(arr, 3));
    }
}
