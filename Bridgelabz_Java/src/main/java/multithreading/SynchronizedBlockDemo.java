package main.java.multithreading;

// Author: Dheeraj Buchha
public class SynchronizedBlockDemo {
    private static final Object LOCK = new Object();
    private static int total;

    private static void addMany(int amount) {
        for (int i = 0; i < amount; i++) {
            synchronized (LOCK) {
                total++;
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread first = new Thread(() -> addMany(1_000));
        Thread second = new Thread(() -> addMany(1_000));
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println("Total: " + total);
    }
}
