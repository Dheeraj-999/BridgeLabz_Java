/*
 * Problem -9 GCR Built-in-Functions Date and Time
 * Date Parsing and Conversion:
 * Write a Java program that takes a date string in one format and converts it
 * to another format. For example, convert "28-09-2026" to "2026/09/28".
 *
 * Hint: Use DateTimeFormatter.parse() and LocalDate.format() for parsing and formatting.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class DateParsing {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter date (dd-MM-yyyy): ");
        String input = sc.nextLine();

        // Define input and output formatters
        DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("yyyy/MM/dd");

        // Parse the input string and format to new pattern
        LocalDate date = LocalDate.parse(input, inputFormat);
        String convertedDate = date.format(outputFormat);

        /* Display the converted date */
        System.out.println("Converted date: " + convertedDate);

        sc.close();
    }
}
