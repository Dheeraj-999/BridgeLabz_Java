/*
 * Problem: Last Occurrence Using Linear Search
 * Find the last index of a target element in an array.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.Linear Search;

public class LastOccurrence {
    // Find last occurrence by scanning from right to left
    public static int lastIndex(int[] arr, int target) {
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] == target) return i; // found last occurrence
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 5};
        System.out.println("Last Index: " + lastIndex(arr, 2));
    }
}
