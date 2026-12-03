package main.java.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

// Author: Dheeraj Buchha
/*
 * Applies the same annotation more than once and reads each instance.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(Labels.class)
@interface Label {
    String value();
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Labels {
    Label[] value();
}

@Label("training")
@Label("java")
class LearningResource {
}

public class RepeatableAnnotationDemo {
    public static void main(String[] args) {
        // getAnnotationsByType returns every repeated annotation.
        String[] labels = Arrays.stream(LearningResource.class.getAnnotationsByType(Label.class))
                .map(Label::value)
                .toArray(String[]::new);
        System.out.println(Arrays.toString(labels));
    }
}
