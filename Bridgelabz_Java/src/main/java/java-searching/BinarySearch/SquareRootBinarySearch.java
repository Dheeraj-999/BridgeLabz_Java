/*
 * Problem: Square Root Using Binary Search
 * Given a non-negative integer, find its integer square root using binary search.
 *
 * Name: Dheeraj Buchha
 * Date: 09/10/2026
 */

package main.java.java-searching.BinarySearch;

public class SquareRootBinarySearch {
    // Compute integer square root
    public static int sqrt(int n) {
        if (n < 2) return n;
        int left = 1, right = n / 2, ans = 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long sq = (long) mid * mid; // avoid overflow
            if (sq == n) {
                return mid;
            } else if (sq < n) {
                ans = mid; // mid is a possible answer
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int n = 27;
        System.out.println("Integer sqrt: " + sqrt(n));
    }
}
