package main.java.multithreading;

// Author: Dheeraj Buchha
/*
 * Shares a counter between two workers while protecting each update.
 */
public class SimpleThreadedCounter {
    private static final class Counter {
        private int value;

        // Synchronization prevents concurrent increments from being lost.
        synchronized void increment() {
            value++;
        }

        synchronized int value() {
            return value;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Runnable task = () -> {
            for (int i = 0; i < 1_000; i++) {
                counter.increment();
            }
        };
        Thread first = new Thread(task);
        Thread second = new Thread(task);
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println("Final count: " + counter.value());
    }
}
