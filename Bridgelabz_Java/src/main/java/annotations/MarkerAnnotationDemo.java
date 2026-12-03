package main.java.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Author: Dheeraj Buchha
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Audited {
}

@Audited
class PaymentRecord {
}

public class MarkerAnnotationDemo {
    public static void main(String[] args) {
        boolean audited = PaymentRecord.class.isAnnotationPresent(Audited.class);
        System.out.println("PaymentRecord audited: " + audited);
    }
}
