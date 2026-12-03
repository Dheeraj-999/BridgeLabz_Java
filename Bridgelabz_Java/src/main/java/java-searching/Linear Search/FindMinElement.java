/*
 * Problem: Find Minimum Element Using Linear Search
 * Scan the array linearly to find the minimum element.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.Linear Search;

public class FindMinElement {
    // Find min by linear scan
    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int num : arr) {
            if (num < min) min = num; // update min
        }
        return min;
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 1, 9, 2};
        System.out.println("Min: " + findMin(arr));
    }
}
