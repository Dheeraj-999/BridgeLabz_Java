package main.java.multithreading;

import java.util.concurrent.atomic.AtomicInteger;

// Author: Dheeraj Buchha
public class AtomicCounterDemo {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger counter = new AtomicInteger();
        Thread[] workers = new Thread[4];
        for (int i = 0; i < workers.length; i++) {
            workers[i] = new Thread(() -> {
                for (int count = 0; count < 1_000; count++) {
                    counter.incrementAndGet();
                }
            }, "counter-" + i);
            workers[i].start();
        }
        for (Thread worker : workers) {
            worker.join();
        }
        System.out.println("Final count: " + counter.get());
    }
}
