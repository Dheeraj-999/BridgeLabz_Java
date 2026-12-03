/*
 * Problem: First Non-Repeated Character
 * Find the first non-repeated character in a string using HashMap.
 *
 * Name: Dheeraj Buchha
 * Date: 08/10/2026
 */

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeated {
    // Find first non-repeated char
    public static char firstNonRepeated(String s) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : s.toCharArray()) map.put(c, map.getOrDefault(c, 0) + 1);
        for (Map.Entry<Character, Integer> e : map.entrySet()) {
            if (e.getValue() == 1) return e.getKey(); // first unique
        }
        return '-';
    }

    public static void main(String[] args) {
        System.out.println(firstNonRepeated("swiss"));
    }
}
