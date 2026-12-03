package main.java.annotations;

import java.util.Arrays;

// Author: Dheeraj Buchha
public class SafeVarargsDemo {
    @SafeVarargs
    private static <T> void printItems(T... items) {
        Arrays.stream(items).forEach(System.out::println);
    }

    public static void main(String[] args) {
        printItems("Java", "annotations", "varargs");
    }
}
