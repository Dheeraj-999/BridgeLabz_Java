package main.java.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

// Author: Dheeraj Buchha
/*
 * Demonstrates method metadata and invocation through reflection.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Example {
    String value();
}

class GreetingService {
    @Example("Creates a greeting")
    public String greet(String name) {
        return "Hello, " + name;
    }
}

public class CustomMethodAnnotation {
    public static void main(String[] args) throws ReflectiveOperationException {
        Method method = GreetingService.class.getMethod("greet", String.class);
        // Read the custom annotation before invoking the annotated method.
        Example example = method.getAnnotation(Example.class);
        System.out.println(example.value());
        System.out.println(method.invoke(new GreetingService(), "Dheeraj"));
    }
}
