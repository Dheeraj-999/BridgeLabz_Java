/*
 * Problem -10 GCR Built-in-Functions Additional
 * Palindrome Number Checker:
 * Write a Java program to check whether a given integer is a palindrome.
 * A palindrome number reads the same forward and backward.
 *
 * Hint: Reverse the number using arithmetic operations and compare with the original.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.util.Scanner;

public class PalindromeNumber {

    // Method to check if a number is palindrome
    static boolean isPalindrome(int number) {
        int original = number;
        int reversed = 0;
        int n = Math.abs(number);

        /* Reverse the number digit by digit */
        while (n > 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit; // build reversed number
            n = n / 10;
        }

        return Math.abs(original) == reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Display palindrome check result
        if (isPalindrome(number)) {
            System.out.println(number + " is a palindrome number.");
        } else {
            System.out.println(number + " is not a palindrome number.");
        }

        sc.close();
    }
}
