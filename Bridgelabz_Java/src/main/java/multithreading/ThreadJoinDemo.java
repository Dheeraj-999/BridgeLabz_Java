package main.java.multithreading;

import java.util.concurrent.atomic.AtomicInteger;

// Author: Dheeraj Buchha
public class ThreadJoinDemo {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger result = new AtomicInteger();
        Thread calculation = new Thread(() -> result.set(20 * 5));
        calculation.start();
        calculation.join();
        System.out.println("Calculation result: " + result.get());
    }
}
