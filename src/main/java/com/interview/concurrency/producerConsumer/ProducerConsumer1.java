package com.interview.concurrency.producerConsumer;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.*;

public class ProducerConsumer1 {
    public static void main(String[] args) throws InterruptedException {

        BlockingQueue<Integer> queue  = new ArrayBlockingQueue<>(10);

        Runnable producer = ()->{
            int value = 0;
            while (true){
                try {
                    queue.put(value);
                    System.out.println("Producer value is " + value);
                    value++;
                    Thread.sleep(100);
                }catch (InterruptedException e){
                   throw new RuntimeException(e);
                }

            }

        };


        Runnable consumer = ()->{
            while (true){
                try {
                  int value = queue.take();
                   System.out.println("Consumer value is " + value);
                   Thread.sleep(100);
                }catch (InterruptedException e){
                   throw new RuntimeException(e);
                }
            }
        };


        ExecutorService executorService = Executors.newFixedThreadPool(2);
        executorService.execute(producer);
        executorService.execute(consumer);

       // Thread.sleep(3000);

        // for gracefully shutdown
       // executorService.shutdownNow();
       // executorService.awaitTermination(1, TimeUnit.SECONDS);

//System.out.println("Executor shut down gracefully");




    }
}
