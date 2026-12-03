package main.java.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

// Author: Dheeraj Buchha
/*
 * Implements a small reflection-based runner for methods marked as tests.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface TestCase {
}

class CalculatorChecks {
    @TestCase
    public void additionWorks() {
        if (2 + 3 != 5) {
            throw new AssertionError("Addition check failed");
        }
    }

    public void helperMethod() {
        System.out.println("This method is not a test.");
    }
}

public class TestAnnotations {
    public static void main(String[] args) throws ReflectiveOperationException {
        CalculatorChecks checks = new CalculatorChecks();
        int passed = 0;
        for (Method method : CalculatorChecks.class.getDeclaredMethods()) {
            // Only methods carrying the test marker are executed.
            if (method.isAnnotationPresent(TestCase.class)) {
                method.invoke(checks);
                passed++;
                System.out.println(method.getName() + " passed");
            }
        }
        System.out.println("Tests passed: " + passed);
    }
}
