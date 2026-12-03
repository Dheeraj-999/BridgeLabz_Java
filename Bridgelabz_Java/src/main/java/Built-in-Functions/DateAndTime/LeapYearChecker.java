/*
 * Problem -7 GCR Built-in-Functions Date and Time
 * Leap Year Checker:
 * Write a Java program that takes a year as input and checks whether it is a leap year.
 * Also display the number of days in February for that year.
 *
 * Hint: Use Year.isLeap() or LocalDate.isLeapYear() from java.time package.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.time.Year;
import java.util.Scanner;

public class LeapYearChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int yearValue = sc.nextInt();

        // Use Year class to check leap year
        Year year = Year.of(yearValue);
        boolean isLeap = year.isLeap();

        /* Display leap year result and days in February */
        if (isLeap) {
            System.out.println(yearValue + " is a leap year.");
            System.out.println("February has 29 days.");
        } else {
            System.out.println(yearValue + " is not a leap year.");
            System.out.println("February has 28 days.");
        }

        sc.close();
    }
}
