/*
 * Problem: Floor and Ceil in a Sorted Array
 * Given a sorted array and a number x, find the floor and ceil of x.
 * Floor is the largest element <= x, ceil is the smallest element >= x.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.BinarySearch;

public class FloorCeil {
    // Find floor value using binary search
    public static int findFloor(int[] arr, int x) {
        int left = 0, right = arr.length - 1, floor = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] <= x) {
                floor = arr[mid]; // possible floor
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return floor;
    }

    // Find ceil value using binary search
    public static int findCeil(int[] arr, int x) {
        int left = 0, right = arr.length - 1, ceil = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] >= x) {
                ceil = arr[mid]; // possible ceil
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ceil;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 8, 10, 10, 12, 19};
        int x = 5;
        System.out.println("Floor: " + findFloor(arr, x));
        System.out.println("Ceil: " + findCeil(arr, x));
    }
}
