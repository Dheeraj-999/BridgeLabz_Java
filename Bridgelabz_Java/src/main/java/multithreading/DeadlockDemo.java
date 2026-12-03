package main.java.multithreading;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

// Author: Dheeraj Buchha
/*
 * Acquires shared resources in a consistent order to prevent deadlock.
 */
public class DeadlockDemo {
    private static final AtomicInteger NEXT_ID = new AtomicInteger();

    private static final class Resource {
        private final int id = NEXT_ID.incrementAndGet();
        private final ReentrantLock lock = new ReentrantLock();
    }

    private static void useBoth(Resource first, Resource second) {
        // A global resource order prevents opposing lock acquisition cycles.
        Resource earlier = first.id < second.id ? first : second;
        Resource later = first.id < second.id ? second : first;
        earlier.lock.lock();
        try {
            later.lock.lock();
            try {
                System.out.println(Thread.currentThread().getName() + " used both resources");
            } finally {
                later.lock.unlock();
            }
        } finally {
            earlier.lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Resource first = new Resource();
        Resource second = new Resource();
        Thread leftToRight = new Thread(() -> useBoth(first, second), "left-to-right");
        Thread rightToLeft = new Thread(() -> useBoth(second, first), "right-to-left");
        leftToRight.start();
        rightToLeft.start();
        leftToRight.join();
        rightToLeft.join();
        System.out.println("Consistent lock ordering avoids deadlock.");
    }
}
