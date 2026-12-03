/*
 * Problem: Balanced Parentheses
 * Check whether an expression has balanced parentheses using a stack.
 *
 * Name: Dheeraj Buchha
 * Date: 07/10/2026
 */

import java.util.Stack;

public class BalancedParentheses {
    // Check balanced parentheses
    public static boolean isBalanced(String s) {
        Stack<Character> st = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') st.push(c); // push opening
            else if (c == ')' || c == '}' || c == ']') {
                if (st.isEmpty()) return false;
                char top = st.pop();
                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '['))
                    return false; // mismatch
            }
        }
        return st.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isBalanced("{[()]}"));
    }
}
