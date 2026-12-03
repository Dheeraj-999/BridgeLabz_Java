package main.java.multithreading;

// Author: Dheeraj Buchha
/*
 * Requests that a sleeping worker stop by interrupting its thread.
 */
public class ThreadInterruptDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try {
                while (!Thread.currentThread().isInterrupted()) {
                    Thread.sleep(100);
                    System.out.println("Worker is active");
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Worker stopped after interruption");
        });

        worker.start();
        Thread.sleep(250);
        // Interrupt wakes the worker if it is currently sleeping.
        worker.interrupt();
        worker.join();
    }
}
