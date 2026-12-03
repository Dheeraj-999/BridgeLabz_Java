/*
 * Problem: Subarray with Sum K
 * Check if there exists a subarray with sum equal to k using HashMap.
 *
 * Name: Dheeraj Buchha
 * Date: 08/10/2026
 */

import java.util.HashMap;

public class SubarrayWithSumK {
    // Check subarray sum equals k
    public static boolean hasSum(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum == k) return true;
            if (map.containsKey(sum - k)) return true; // found subarray
            map.put(sum, i);
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(hasSum(new int[]{10, 2, -2, -20, 10}, -10));
    }
}
