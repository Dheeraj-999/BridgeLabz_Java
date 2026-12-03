/*
 * Problem -2 GCR Built-in-Functions Additional
 * Temperature Converter:
 * Write a Java program that converts temperature between Celsius and Fahrenheit.
 * The program should take user choice and temperature value, then display the converted result.
 *
 * Hint: Use built-in arithmetic operations and methods for conversion.
 * Formula: F = (C * 9/5) + 32, C = (F - 32) * 5/9
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.util.Scanner;

public class TemperatureConverter {

    // Convert Celsius to Fahrenheit
    static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32; // apply conversion formula
    }

    // Convert Fahrenheit to Celsius
    static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9; // apply conversion formula
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        /* Perform conversion based on user choice */
        if (choice == 1) {
            System.out.print("Enter temperature in Celsius: ");
            double celsius = sc.nextDouble();
            System.out.println("Temperature in Fahrenheit: " + celsiusToFahrenheit(celsius));
        } else if (choice == 2) {
            System.out.print("Enter temperature in Fahrenheit: ");
            double fahrenheit = sc.nextDouble();
            System.out.println("Temperature in Celsius: " + fahrenheitToCelsius(fahrenheit));
        } else {
            System.out.println("Invalid choice."); // handle invalid input
        }

        sc.close();
    }
}
