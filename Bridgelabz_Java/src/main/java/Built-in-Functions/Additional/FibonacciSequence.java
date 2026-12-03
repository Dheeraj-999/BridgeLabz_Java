/*
 * Problem -5 GCR Built-in-Functions Additional
 * Fibonacci Sequence Generator:
 * Write a Java program to generate the Fibonacci sequence up to n terms.
 * Take the number of terms from the user and print the sequence.
 *
 * Hint: Each term is the sum of the previous two terms.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.util.Scanner;

public class FibonacciSequence {

    // Method to print Fibonacci sequence up to n terms
    static void printFibonacci(int terms) {
        int first = 0;
        int second = 1;

        /* Generate and print each term */
        for (int i = 1; i <= terms; i++) {
            System.out.print(first + " ");

            int next = first + second; // calculate next term
            first = second;
            second = next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int terms = sc.nextInt();

        // Validate input
        if (terms <= 0) {
            System.out.println("Please enter a positive number of terms.");
        } else {
            System.out.println("Fibonacci sequence:");
            printFibonacci(terms);
        }

        sc.close();
    }
}
