/*
 * Problem -5 GCR Built-in-Functions Date and Time
 * Display Current Date and Time:
 * Write a Java program to display the current date, current time, and current date-time
 * using the Java 8 Date and Time API.
 *
 * Hint: Use LocalDate.now(), LocalTime.now(), and LocalDateTime.now().
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

public class CurrentDateTime {

    public static void main(String[] args) {
        // Get current date using LocalDate
        LocalDate currentDate = LocalDate.now();

        // Get current time using LocalTime
        LocalTime currentTime = LocalTime.now();

        // Get current date and time using LocalDateTime
        LocalDateTime currentDateTime = LocalDateTime.now();

        /* Display all current date/time values */
        System.out.println("Current Date: " + currentDate);
        System.out.println("Current Time: " + currentTime);
        System.out.println("Current Date and Time: " + currentDateTime);
    }
}
