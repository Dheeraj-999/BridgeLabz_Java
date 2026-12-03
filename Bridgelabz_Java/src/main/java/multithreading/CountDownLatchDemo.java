package main.java.multithreading;

import java.util.concurrent.CountDownLatch;

// Author: Dheeraj Buchha
/*
 * Coordinates worker readiness and releases all workers from one gate.
 */
public class CountDownLatchDemo {
    public static void main(String[] args) throws InterruptedException {
        int workerCount = 3;
        CountDownLatch ready = new CountDownLatch(workerCount);
        CountDownLatch start = new CountDownLatch(1);
        Thread[] workers = new Thread[workerCount];

        for (int i = 0; i < workerCount; i++) {
            int workerId = i;
            workers[i] = new Thread(() -> {
                ready.countDown();
                try {
                    start.await();
                    System.out.println("Worker " + workerId + " started");
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                }
            });
            workers[i].start();
        }

        // Do not release the workers until every one is ready.
        ready.await();
        System.out.println("All workers are ready");
        start.countDown();
        for (Thread worker : workers) {
            worker.join();
        }
    }
}
