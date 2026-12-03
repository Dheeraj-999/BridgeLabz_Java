/*
 * Problem -7 GCR Built-in-Functions Additional
 * GCD and LCM Calculator:
 * Write a Java program to find the Greatest Common Divisor (GCD) and
 * Least Common Multiple (LCM) of two numbers.
 *
 * Hint: Use the Euclidean algorithm for GCD. LCM = (a * b) / GCD.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.util.Scanner;

public class GcdLcmCalculator {

    // Method to calculate GCD using Euclidean algorithm
    static int calculateGcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int temp = b;
            b = a % b; // remainder becomes new b
            a = temp;
        }
        return a;
    }

    // Method to calculate LCM using GCD
    static int calculateLcm(int a, int b) {
        if (a == 0 || b == 0) {
            return 0; // LCM is 0 if either number is 0
        }
        return Math.abs(a * b) / calculateGcd(a, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        int gcd = calculateGcd(num1, num2);
        int lcm = calculateLcm(num1, num2);

        System.out.println("GCD: " + gcd);
        System.out.println("LCM: " + lcm);

        sc.close();
    }
}
