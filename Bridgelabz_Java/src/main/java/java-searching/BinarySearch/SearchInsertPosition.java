/*
 * Problem: Search Insert Position
 * Given a sorted array and a target value, return the index if found.
 * If not, return the index where it would be inserted in order using binary search.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.BinarySearch;

public class SearchInsertPosition {
    // Binary search to find target or insert position
    public static int searchInsert(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // middle index
            if (arr[mid] == target) {
                return mid; // target found
            } else if (arr[mid] < target) {
                left = mid + 1; // search right half
            } else {
                right = mid - 1; // search left half
            }
        }
        return left; // insert position
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 6};
        int target = 5;
        System.out.println("Insert Position: " + searchInsert(arr, target));
    }
}
