package main.java.annotations;

import java.util.Arrays;

// Author: Dheeraj Buchha
/*
 * Shows a safe generic varargs method with its compiler warning suppressed.
 */
public class SafeVarargsDemo {
    // The method only reads the supplied values and does not expose the array.
    @SafeVarargs
    private static <T> void printItems(T... items) {
        Arrays.stream(items).forEach(System.out::println);
    }

    public static void main(String[] args) {
        printItems("Java", "annotations", "varargs");
    }
}
