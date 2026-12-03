/*
 * Problem -6 GCR Built-in-Functions Additional
 * Prime Number Checker:
 * Write a Java program to check whether a given number is prime or not.
 * Use an efficient approach by checking divisibility up to the square root of the number.
 *
 * Hint: Use Math.sqrt() to reduce the number of checks.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.util.Scanner;

public class PrimeChecker {

    // Method to check if a number is prime
    static boolean isPrime(int number) {
        if (number <= 1) {
            return false; // numbers <= 1 are not prime
        }

        /* Check divisibility up to square root */
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false; // found a divisor
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Display result based on prime check
        if (isPrime(number)) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }

        sc.close();
    }
}
