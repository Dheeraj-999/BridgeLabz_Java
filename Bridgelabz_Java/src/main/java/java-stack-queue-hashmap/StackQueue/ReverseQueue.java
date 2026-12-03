/*
 * Problem: Reverse a Queue
 * Reverse the elements of a queue using a stack.
 *
 * Name: Dheeraj Buchha
 * Date: 07/10/2026
 */

import java.util.*;

public class ReverseQueue {
    // Reverse queue using stack
    public static void reverse(Queue<Integer> q) {
        Stack<Integer> st = new Stack<>();
        while (!q.isEmpty()) st.push(q.remove()); // queue -> stack
        while (!st.isEmpty()) q.add(st.pop());    // stack -> queue
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>(Arrays.asList(1, 2, 3, 4));
        reverse(q);
        System.out.println(q);
    }
}
