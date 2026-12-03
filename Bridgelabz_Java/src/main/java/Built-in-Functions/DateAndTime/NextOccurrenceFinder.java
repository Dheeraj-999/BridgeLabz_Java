/*
 * Problem -10 GCR Built-in-Functions Date and Time
 * Find Next Occurrence of a Day:
 * Write a Java program that takes a day of the week as input and finds the date
 * of its next occurrence from today.
 *
 * Hint: Use TemporalAdjusters.next(DayOfWeek) from java.time.temporal package.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;
import java.util.Scanner;

public class NextOccurrenceFinder {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day of week (e.g., MONDAY): ");
        String dayInput = sc.nextLine().toUpperCase();

        // Parse the day and find next occurrence from today
        DayOfWeek targetDay = DayOfWeek.valueOf(dayInput);
        LocalDate today = LocalDate.now();
        LocalDate nextDate = today.with(TemporalAdjusters.next(targetDay));

        /* Display the next occurrence date */
        System.out.println("Today: " + today);
        System.out.println("Next " + targetDay + " is on: " + nextDate);

        sc.close();
    }
}
