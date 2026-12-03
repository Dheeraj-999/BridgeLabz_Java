package main.java.multithreading;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

// Author: Dheeraj Buchha
/*
 * Uses a bounded blocking queue to pass values between two threads.
 */
public class ProducerConsumer {
    private static final int STOP = -1;

    public static void main(String[] args) throws InterruptedException {
        // Queue operations block safely when the buffer is full or empty.
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);
        Thread producer = new Thread(() -> {
            try {
                for (int value = 1; value <= 5; value++) {
                    queue.put(value);
                    System.out.println("Produced " + value);
                }
                queue.put(STOP);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });
        Thread consumer = new Thread(() -> {
            try {
                int value;
                while ((value = queue.take()) != STOP) {
                    System.out.println("Consumed " + value);
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
    }
}
