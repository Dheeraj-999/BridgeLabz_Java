package main.java.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Author: Dheeraj Buchha
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Revision {
    int value();

    String note() default "Example";
}

public class CreateAnnotations {
    @Revision(value = 1, note = "First version")
    private static class Sample {
    }

    public static void main(String[] args) {
        Revision revision = Sample.class.getAnnotation(Revision.class);
        System.out.println("Revision " + revision.value() + ": " + revision.note());
    }
}
