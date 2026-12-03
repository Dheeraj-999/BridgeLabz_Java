/*
 * Java Classes and Objects, Level 2
 * Program to Convert Temperature
 * Problem Statement: Create a Temperature class with methods to convert
 * Celsius to Fahrenheit and Fahrenheit to Celsius. Display the converted values.
 *
 * Author: Dheeraj Buchha
 * Date: 28-09-2026
 */

import java.util.Scanner;

class Temperature {
    // Convert Celsius to Fahrenheit
    double toFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // Convert Fahrenheit to Celsius
    double toCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Temperature temp = new Temperature(); // create Temperature object

        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();
        System.out.println("Fahrenheit: " + temp.toFahrenheit(celsius));

        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = sc.nextDouble();
        System.out.println("Celsius: " + temp.toCelsius(fahrenheit));

        sc.close(); // close scanner
    }
}
