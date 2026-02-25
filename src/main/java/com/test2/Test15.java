package com.test2;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Test15 {


    public static void main(String[] args) {

        EvenOdd evenOdd = new EvenOdd();

         Runnable runnableOdd = () -> {
             for (int i = 0; i <=10; i++) {
                 if (i % 2 == 1) {
                     evenOdd.odd(i);
                     //System.out.println("=========Odd======="+i);
                 }
             }
         };


         Runnable runnableEven = () -> {
             for (int i = 2; i <=10; i++) {
                 if (i % 2 == 0) {
                     evenOdd.even(i);
                   //  System.out.println("=========Even======="+i);
                 }
             }
         };

         new Thread(runnableOdd).start();
         new Thread(runnableEven).start();

//==========================================================================
// Odd Even
//===========================================================================
        BlockingQueue<Integer> blockingQueue = new ArrayBlockingQueue<>(1);

        Runnable oddOdd = () -> {
            for (int i = 1; i <= 9; i+=2) {

                    try {
                        blockingQueue.put(i);
                        System.out.println(i);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

        };

        Runnable oddEven = () -> {
            for (int i = 2; i <= 10; i+=2) {
                try {
                    blockingQueue.take();
                    System.out.println(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        };


        new Thread(oddOdd).start();
        new Thread(oddEven).start();

    }
}
