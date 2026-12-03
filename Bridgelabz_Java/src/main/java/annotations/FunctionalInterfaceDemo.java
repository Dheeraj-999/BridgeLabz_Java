package main.java.annotations;

// Author: Dheeraj Buchha
/*
 * Uses a functional interface as the target type of a lambda expression.
 */
@FunctionalInterface
interface TextOperation {
    String apply(String input);
}

public class FunctionalInterfaceDemo {
    public static void main(String[] args) {
        // The lambda supplies the interface's single abstract operation.
        TextOperation trimAndUppercase = text -> text.trim().toUpperCase();
        System.out.println(trimAndUppercase.apply("  annotations  "));
    }
}
