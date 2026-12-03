package main.java.multithreading;

// Author: Dheeraj Buchha
/*
 * Compares thread priority settings without assuming a fixed run order.
 */
public class ThreadPriorityDemo {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> System.out.println(
                Thread.currentThread().getName() + " priority=" + Thread.currentThread().getPriority());
        Thread low = new Thread(task, "low-priority");
        Thread high = new Thread(task, "high-priority");
        // Priorities are hints to the scheduler, not synchronization tools.
        low.setPriority(Thread.MIN_PRIORITY);
        high.setPriority(Thread.MAX_PRIORITY);
        low.start();
        high.start();
        low.join();
        high.join();
        System.out.println("Priority is a scheduling hint, not an execution-order guarantee.");
    }
}
