/*
 * Problem: Peak Index in a Mountain Array
 * Given a mountain array, find the peak index using binary search.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.BinarySearch;

public class SearchInMountainArray {
    // Find peak index in mountain array
    public static int peakIndex(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < arr[mid + 1]) {
                left = mid + 1; // peak is on right
            } else {
                right = mid; // peak is on left or at mid
            }
        }
        return left;
    }

    public static void main(String[] args) {
        int[] arr = {0, 2, 4, 6, 5, 3, 1};
        System.out.println("Peak Index: " + peakIndex(arr));
    }
}
