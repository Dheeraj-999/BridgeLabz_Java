package main.java.multithreading;

import java.util.concurrent.atomic.AtomicInteger;

// Author: Dheeraj Buchha
/*
 * Waits for a worker to finish before reading its result.
 */
public class ThreadJoinDemo {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger result = new AtomicInteger();
        Thread calculation = new Thread(() -> result.set(20 * 5));
        calculation.start();
        // join establishes that the calculation is complete before reading.
        calculation.join();
        System.out.println("Calculation result: " + result.get());
    }
}
