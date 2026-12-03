/*
 * Java Classes and Objects, Level 2
 * Program to Check Even or Odd Number
 * Problem Statement: Create an EvenOddChecker class with a method to check
 * whether a given number is even or odd. Display the result.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.util.Scanner;

class EvenOddChecker {
    // Method to check if number is even
    boolean isEven(int number) {
        return number % 2 == 0; // even when divisible by 2
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EvenOddChecker checker = new EvenOddChecker(); // create object

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        /* Display whether the number is even or odd */
        if (checker.isEven(number)) {
            System.out.println(number + " is Even.");
        } else {
            System.out.println(number + " is Odd.");
        }

        sc.close();
    }
}
