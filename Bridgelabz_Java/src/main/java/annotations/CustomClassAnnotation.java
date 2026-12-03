package main.java.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Author: Dheeraj Buchha
/*
 * Attaches descriptive metadata to a class using a custom annotation.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface ComponentInfo {
    String name();

    String version() default "1.0";
}

@ComponentInfo(name = "ReportService", version = "2.1")
class ReportService {
}

public class CustomClassAnnotation {
    public static void main(String[] args) {
        // Class metadata can be inspected while the program is running.
        ComponentInfo info = ReportService.class.getAnnotation(ComponentInfo.class);
        System.out.println(info.name() + " version " + info.version());
    }
}
