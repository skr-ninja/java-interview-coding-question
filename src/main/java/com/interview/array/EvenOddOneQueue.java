package com.interview.array;

import java.util.concurrent.*;

public class EvenOddOneQueue {

    static BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(1);

    public static void main(String[] args) {

        Thread even = new Thread(() -> {
            for (int i = 0; i <= 10; i += 2) {
                try {
                    queue.put(i);                    // Print even by putting
                    System.out.println("Even: " + i);
                    Thread.sleep(100);               // optional
                } catch (Exception e) {}
            }
        });

        Thread odd = new Thread(() -> {
            for (int i = 1; i <= 10; i += 2) {
                try {
                    queue.take();                    // Wait for even to print
                    System.out.println(" Odd: " + i);
                    queue.put(i);                    // Allow next even
                } catch (Exception e) {}
            }
        });

        even.start();
        odd.start();
    }
}