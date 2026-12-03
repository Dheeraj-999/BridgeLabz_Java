package main.java.multithreading;

// Author: Dheeraj Buchha
public class VolatileDemo {
    private static volatile boolean running = true;

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            long checks = 0;
            while (running) {
                checks++;
                Thread.onSpinWait();
            }
            System.out.println("Worker observed stop after " + checks + " checks");
        });

        worker.start();
        Thread.sleep(20);
        running = false;
        worker.join();
    }
}
