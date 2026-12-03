/*
 * Problem -6 GCR Built-in-Functions Date and Time
 * Calculate Difference Between Two Dates:
 * Write a Java program that takes two dates as input and calculates the difference
 * between them in days, months, and years.
 *
 * Hint: Use ChronoUnit.DAYS.between() or Period.between() from java.time package.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class DateDifference {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first date (yyyy-MM-dd): ");
        LocalDate date1 = LocalDate.parse(sc.nextLine());

        System.out.print("Enter second date (yyyy-MM-dd): ");
        LocalDate date2 = LocalDate.parse(sc.nextLine());

        // Calculate period difference for years, months, days
        Period period = Period.between(date1.isBefore(date2) ? date1 : date2,
                date1.isBefore(date2) ? date2 : date1);

        // Calculate total days between the two dates
        long totalDays = Math.abs(ChronoUnit.DAYS.between(date1, date2));

        /* Display the calculated differences */
        System.out.println("Difference: " + period.getYears() + " years, "
                + period.getMonths() + " months, " + period.getDays() + " days");
        System.out.println("Total days between: " + totalDays);

        sc.close();
    }
}
