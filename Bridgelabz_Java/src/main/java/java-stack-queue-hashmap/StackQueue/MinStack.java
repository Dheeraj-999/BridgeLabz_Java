/*
 * Problem: Min Stack
 * Design a stack that supports push, pop, top, and getMin in O(1).
 *
 * Name: Dheeraj Buchha
 * Date: 07/10/2026
 */

import java.util.Stack;

public class MinStack {
    private Stack<Integer> stack = new Stack<>();
    private Stack<Integer> minStack = new Stack<>(); // tracks minimums

    // Push element
    public void push(int x) {
        stack.push(x);
        if (minStack.isEmpty() || x <= minStack.peek()) minStack.push(x);
    }

    // Pop element
    public void pop() {
        int removed = stack.pop();
        if (removed == minStack.peek()) minStack.pop();
    }

    // Get minimum
    public int getMin() { return minStack.peek(); }

    public static void main(String[] args) {
        MinStack ms = new MinStack();
        ms.push(3); ms.push(5); ms.push(2);
        System.out.println(ms.getMin()); // 2
        ms.pop();
        System.out.println(ms.getMin()); // 3
    }
}
