/*
 * Problem: Frequency Count Using HashMap
 * Count frequency of each element in an array using HashMap.
 *
 * Name: Dheeraj Buchha
 * Date: 08/10/2026
 */

import java.util.HashMap;

public class FrequencyCount {
    // Count frequencies
    public static void countFreq(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1); // update count
        }
        System.out.println(map);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 3};
        countFreq(arr);
    }
}
