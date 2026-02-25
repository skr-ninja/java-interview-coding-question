package com.interview.concurrecny;

public class Counter {
    int count = 0;
    synchronized void increment() {
        count++;
    }

    public static class RaceDemo{
        public static void main(String[] args) throws InterruptedException {
            Counter counter = new Counter();
            counter.increment();

            Thread t1 = new Thread(()->{
             for (int i = 0; i < 1000; i++) {
                 counter.increment();
             }
            });

            Thread t2 = new Thread(()->{
           for (int i = 0; i < 1000; i++) {
               counter.increment();
           }
            });

            t1.start();
            t2.start();
            t1.join();
            t2.join();

            System.out.println(counter.count);
        }
    }
}
