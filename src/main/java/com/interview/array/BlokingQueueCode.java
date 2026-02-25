package com.interview.array;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

public class BlokingQueueCode {

    public static void main(String[] args) throws InterruptedException {

 /*       BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(1);


        Runnable even = ()->{
            for (int i = 0; i < 10; i=i+2) {
                try {
                    queue.put(i);
                    System.out.println("Even: " + i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Runnable odd = ()->{
            for (int i = 1; i < 10; i=i+2) {
                try {
                    queue.take();
                    System.out.println("Odd: " + i);
                    queue.put(i); // next even
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };




        Thread oddThread = new Thread(odd);
        oddThread.start();
        Thread evenThread = new Thread(even);
        evenThread.start();


        BlockingQueue<Integer> q = new ArrayBlockingQueue<>(1);

        new Thread(() -> {
            for (int i = 0; i <= 10; i += 2) {
                System.out.println(i);
                try {
                    q.put(1);
                    if (i < 10) q.take();
                } catch (Exception e) {
                }
            }
        }).start();
        new Thread(() -> {
            for (int i = 1; i <= 9; i += 2) {
                try {
                    q.take();
                    System.out.println(i);
                    q.put(1);
                } catch (Exception e) {
                }
            }
        }).start();

        q.put(1); // start*/



        //==============================
        System.out.println("===========Thread=================");

       /* BlockingQueue<Integer> queue1 = new ArrayBlockingQueue<>(1);

        Thread oddThread1 = new Thread(() -> {
            for (int i = 1; i <= 10; i += 2) {
                try {
                    queue1.take();
                    System.out.println("Odd: " + i);
                    queue1.put(i);
                }catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread evenThread1 = new Thread(() -> {
            for (int i = 0; i <= 10; i += 2) {
                try {
                    queue1.put(i);
                    System.out.println("Even: " + i);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        );


        oddThread1.start();
        evenThread1.start();
        oddThread1.join();
        evenThread1.join();*/

        int MAX = 10;
        PriorityBlockingQueue<Integer> oddQueue = new PriorityBlockingQueue<>(1);
        PriorityBlockingQueue<Integer> evenQueue = new PriorityBlockingQueue<>(1);

        // Start by letting the odd thread run first
        oddQueue.add(1);


        Thread oddThread = new Thread(() -> {
            for (int i = 1; i <= MAX; i+=2) {
                try {
                    oddQueue.take();
                    System.out.println("Odd: " + i);
                    evenQueue.put(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });


        Thread evenThread = new Thread(() -> {
            for (int i = 2; i <= MAX; i+=2) {
                try {
                    evenQueue.take();
                    System.out.println("Even: " + i);
                    oddQueue.put(i);
                }catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        oddThread.start();
        evenThread.start();

    }
}
