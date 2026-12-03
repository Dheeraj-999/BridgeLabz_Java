/*
 * Problem -8 GCR Built-in-Functions Additional
 * Maximum of Three Numbers:
 * Write a Java program to find the maximum of three numbers entered by the user.
 * Use both conditional logic and the built-in Math.max() method.
 *
 * Hint: Math.max(a, b) returns the larger of two values.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.util.Scanner;

public class MaxOfThree {

    // Method to find maximum using Math.max()
    static int findMax(int a, int b, int c) {
        return Math.max(a, Math.max(b, c)); // compare in pairs
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        System.out.print("Enter third number: ");
        int num3 = sc.nextInt();

        int max = findMax(num1, num2, num3);
        System.out.println("Maximum number is: " + max);

        sc.close();
    }
}
