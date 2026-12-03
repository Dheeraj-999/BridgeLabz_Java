/*
 * Problem -1 GCR Built-in-Functions Additional
 * Number Guessing Game:
 * Write a Java program where the computer generates a random number between 1 and 100,
 * and the user tries to guess it. After each guess, display whether the guess is too high,
 * too low, or correct. Also count the number of attempts.
 *
 * Hint: Use Math.random() to generate the random number.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.util.Scanner;

public class numberGuessing {

    // Method to generate a random number in a given range
    static int generateNumber(int min, int max) {
        // Math.random() returns a value between 0.0 and 1.0
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int target = generateNumber(1, 100); // generate number between 1 and 100
        int attempts = 0;
        int guess = -1;

        System.out.println("Guess the number between 1 and 100:");

        /* Loop until the user guesses the correct number */
        while (guess != target) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++; // count each attempt

            if (guess < target) {
                System.out.println("Too low! Try again.");
            } else if (guess > target) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("Correct! You guessed it in " + attempts + " attempts.");
            }
        }

        sc.close(); // close scanner resource
    }
}
