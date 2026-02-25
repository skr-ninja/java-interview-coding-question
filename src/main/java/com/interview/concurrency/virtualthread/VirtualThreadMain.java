package com.interview.concurrency.virtualthread;

public class VirtualThreadMain {

    public static void main(String[] args) {
        int numberOfThreads= 10_000_00_0;


        Runnable runnable = ()->{

            String threadName = Thread.currentThread().getName();
            //System.out.println(threadName);
            System.out.println("Fetching data : "+threadName);
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        };

        for (int i = 0; i < numberOfThreads; i++) {

           // Thread thread = new Thread(runnable);
            Thread thread = Thread.ofVirtual().unstarted(runnable);
           // thread.setDaemon(true);
            thread.start();
            System.out.println(String.format("Thread Number: %S", i));


        }
    }
}
