/*
 * Problem: Check Anagrams Using HashMap
 * Check whether two strings are anagrams by comparing character frequencies.
 *
 * Name: Dheeraj Buchha
 * Date: 08/10/2026
 */

import java.util.HashMap;

public class CheckAnagrams {
    // Check if two strings are anagrams
    public static boolean areAnagrams(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : s1.toCharArray()) map.put(c, map.getOrDefault(c, 0) + 1);
        for (char c : s2.toCharArray()) {
            if (!map.containsKey(c)) return false;
            map.put(c, map.get(c) - 1);
            if (map.get(c) == 0) map.remove(c);
        }
        return map.isEmpty(); // all matched
    }

    public static void main(String[] args) {
        System.out.println(areAnagrams("listen", "silent"));
    }
}
