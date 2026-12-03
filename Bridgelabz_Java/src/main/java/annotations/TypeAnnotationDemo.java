package main.java.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

// Author: Dheeraj Buchha
/*
 * Places a custom annotation on a type use and inspects the return type.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE_USE)
@interface NonEmpty {
}

class MessageProvider {
    public @NonEmpty String message() {
        return "Ready";
    }
}

public class TypeAnnotationDemo {
    public static void main(String[] args) throws ReflectiveOperationException {
        Method method = MessageProvider.class.getMethod("message");
        // AnnotatedType exposes metadata applied to the return type.
        boolean marked = method.getAnnotatedReturnType().isAnnotationPresent(NonEmpty.class);
        System.out.println("Return type marked non-empty: " + marked);
        System.out.println(new MessageProvider().message());
    }
}
