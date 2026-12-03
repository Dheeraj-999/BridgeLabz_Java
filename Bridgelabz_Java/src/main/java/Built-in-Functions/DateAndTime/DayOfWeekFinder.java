/*
 * Problem -8 GCR Built-in-Functions Date and Time
 * Day of Week Finder:
 * Write a Java program that takes a date as input and displays the day of the week
 * for that date (e.g., Monday, Tuesday).
 *
 * Hint: Use LocalDate.getDayOfWeek() from java.time package.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.Scanner;

public class DayOfWeekFinder {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a date (yyyy-MM-dd): ");
        String input = sc.nextLine();

        LocalDate date = LocalDate.parse(input); // parse input date

        // Get the day of week from the date
        DayOfWeek dayOfWeek = date.getDayOfWeek();

        /* Display the day of week */
        System.out.println("The day of the week is: " + dayOfWeek);

        sc.close();
    }
}
