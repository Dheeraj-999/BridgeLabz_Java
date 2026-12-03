/*
 * Problem: Linear Search for an Element
 * Given an array and a key, find the index of key using linear search.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.Linear Search;

public class SearchElement {
    // Linear search implementation
    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) return i; // key found
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 4, 2};
        System.out.println("Index: " + linearSearch(arr, 4));
    }
}
