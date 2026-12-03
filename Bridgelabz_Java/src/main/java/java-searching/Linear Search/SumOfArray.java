/*
 * Problem: Sum of Array Elements Using Linear Traversal
 * Compute sum of array elements by linear scan.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.Linear Search;

public class SumOfArray {
    // Sum array elements
    public static int sum(int[] arr) {
        int total = 0;
        for (int num : arr) total += num; // accumulate
        return total;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Sum: " + sum(arr));
    }
}
