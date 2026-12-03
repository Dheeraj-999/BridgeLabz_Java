/*
 * Problem -4 GCR Built-in-Functions Additional
 * Factorial Using Recursion:
 * Write a Java program to calculate the factorial of a given number using recursion.
 * The program should handle invalid input such as negative numbers.
 *
 * Hint: Factorial of n is n * factorial(n-1), and factorial of 0 is 1.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.util.Scanner;

public class FactorialRecursion {

    // Recursive method to calculate factorial
    static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1; // base case
        }
        return n * factorial(n - 1); // recursive call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int number = sc.nextInt();

        /* Validate input before calculating factorial */
        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long result = factorial(number);
            System.out.println("Factorial of " + number + " is: " + result);
        }

        sc.close();
    }
}
