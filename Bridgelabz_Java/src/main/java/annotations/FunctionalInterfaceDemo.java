package main.java.annotations;

// Author: Dheeraj Buchha
@FunctionalInterface
interface TextOperation {
    String apply(String input);
}

public class FunctionalInterfaceDemo {
    public static void main(String[] args) {
        TextOperation trimAndUppercase = text -> text.trim().toUpperCase();
        System.out.println(trimAndUppercase.apply("  annotations  "));
    }
}
