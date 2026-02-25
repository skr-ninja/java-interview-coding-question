package com.interview.concurrency.producerConsumer;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProducerConsumerUsingBlockingQueue {

    public static void main(String[] args){

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);

        Runnable producer = ()->{
             int value =0;

             try {

                 while (true){
                     queue.put(value);
                     System.out.println("Produced value: " + value);
                     value++;
                     Thread.sleep(100);
                 }
             }catch (InterruptedException e){
                 e.printStackTrace();
             }
        };

        Runnable consumer = ()->{


            while (true){
                try {
                    int value =queue.take();
                    System.out.println("Consumed value: " + value);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

       //new Thread(producer).start();
      //new Thread(consumer).start();

        ExecutorService executorService = Executors.newFixedThreadPool(2);
        executorService.execute(producer);
        executorService.execute(consumer);
        executorService.shutdown();

    }
}
