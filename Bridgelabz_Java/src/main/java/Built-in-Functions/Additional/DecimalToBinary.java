/*
 * Problem -9 GCR Built-in-Functions Additional
 * Decimal to Binary Converter:
 * Write a Java program to convert a decimal number into its binary representation.
 * Do not use built-in conversion methods like Integer.toBinaryString().
 *
 * Hint: Repeatedly divide the number by 2 and store remainders.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.util.Scanner;

public class DecimalToBinary {

    // Method to convert decimal to binary string
    static String toBinary(int number) {
        if (number == 0) {
            return "0"; // special case for zero
        }

        String binary = "";
        int n = Math.abs(number);

        /* Build binary by collecting remainders */
        while (n > 0) {
            int remainder = n % 2;
            binary = remainder + binary; // prepend remainder
            n = n / 2;
        }

        return number < 0 ? "-" + binary : binary;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int number = sc.nextInt();

        String binary = toBinary(number);
        System.out.println("Binary representation: " + binary);

        sc.close();
    }
}
