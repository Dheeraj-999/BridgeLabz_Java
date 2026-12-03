/*
 * Problem: Next Greater Element
 * For each element in array, find the next greater element to its right.
 *
 * Name: Dheeraj Buchha
 * Date: 07/10/2026
 */

import java.util.*;

public class NextGreaterElement {
    // Find next greater elements
    public static int[] nextGreater(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() <= arr[i]) st.pop(); // remove smaller
            res[i] = st.isEmpty() ? -1 : st.peek();
            st.push(arr[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(nextGreater(new int[]{4, 5, 2, 25})));
    }
}
