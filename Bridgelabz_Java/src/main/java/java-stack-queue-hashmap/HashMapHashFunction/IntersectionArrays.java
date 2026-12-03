/*
 * Problem: Intersection of Two Arrays
 * Find common elements between two arrays using HashMap/HashSet.
 *
 * Name: Dheeraj Buchha
 * Date: 08/10/2026
 */

import java.util.*;

public class IntersectionArrays {
    // Find intersection
    public static void intersection(int[] a, int[] b) {
        Set<Integer> set = new HashSet<>();
        Set<Integer> result = new HashSet<>();
        for (int n : a) set.add(n);
        for (int n : b) if (set.contains(n)) result.add(n); // common element
        System.out.println(result);
    }

    public static void main(String[] args) {
        intersection(new int[]{1,2,2,1}, new int[]{2,2});
    }
}
