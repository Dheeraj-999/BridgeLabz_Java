/*
 * Problem: Generate Binary Numbers Using Queue
 * Generate binary numbers from 1 to n using a queue.
 *
 * Name: Dheeraj Buchha
 * Date: 07/10/2026
 */

import java.util.*;

public class GenerateBinaryNumbers {
    // Generate binary numbers from 1 to n
    public static void generate(int n) {
        Queue<String> q = new LinkedList<>();
        q.add("1");
        for (int i = 0; i < n; i++) {
            String curr = q.remove();
            System.out.print(curr + " ");
            q.add(curr + "0"); // append 0
            q.add(curr + "1"); // append 1
        }
    }

    public static void main(String[] args) {
        generate(10);
    }
}
