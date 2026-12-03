/*
 * Problem: Find Maximum Element Using Linear Search
 * Scan the array linearly to find the maximum element.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.Linear Search;

public class FindMaxElement {
    // Find max by linear scan
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) max = num; // update max
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 1, 9, 2};
        System.out.println("Max: " + findMax(arr));
    }
}
