package main.java.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Author: Dheeraj Buchha
/*
 * A marker annotation adds a flag to a type without defining values.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Audited {
}

@Audited
class PaymentRecord {
}

public class MarkerAnnotationDemo {
    public static void main(String[] args) {
        // Check whether the marker is present on the class.
        boolean audited = PaymentRecord.class.isAnnotationPresent(Audited.class);
        System.out.println("PaymentRecord audited: " + audited);
    }
}
