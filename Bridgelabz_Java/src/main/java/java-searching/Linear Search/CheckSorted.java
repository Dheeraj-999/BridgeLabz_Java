/*
 * Problem: Check if Array is Sorted
 * Linearly check whether an array is sorted in ascending order.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.Linear Search;

public class CheckSorted {
    // Check ascending order
    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) return false; // order broken
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Sorted: " + isSorted(arr));
    }
}
