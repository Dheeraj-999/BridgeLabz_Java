/*
 * Problem: Search String in Array
 * Use linear search to find a string in a string array.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.Linear Search;

public class SearchString {
    // Linear search for strings
    public static int search(String[] arr, String key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(key)) return i; // match found
        }
        return -1;
    }

    public static void main(String[] args) {
        String[] arr = {"apple", "banana", "mango"};
        System.out.println("Index: " + search(arr, "mango"));
    }
}
