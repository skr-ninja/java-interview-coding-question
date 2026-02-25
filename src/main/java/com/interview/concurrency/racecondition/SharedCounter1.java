package com.interview.concurrency.racecondition;

public class SharedCounter1 {

    int counter = 0;
    int counter2 = 0;
    static int counter3 = 0;



    // using method locking (whole method locking)
    public synchronized void increment() {
        counter++;
    }

    //

    public void increment1() {
        // no need to locking whole method
        synchronized (SharedCounter1.this) {
            counter2++;
        }
    }

    public static void increment2() {

        synchronized (SharedCounter1.class) {
            counter3++;
        }
    }

    public int getCounter() {
        return counter;
    }


    public static void main(String[] args) {
        SharedCounter1 sharedCounter1 = new SharedCounter1();

        Runnable runnable = () -> {

            System.out.println("Thread 1 is started");
            for (int i = 0; i < 5000; i++) {
                sharedCounter1.increment();

            }

            System.out.println("Thread 1 is Completed");

        };

        Runnable runnable1 = () -> {
            System.out.println("Thread 2 is started");
            for (int i = 0; i < 10000; i++) {
                sharedCounter1.increment();
            }
            System.out.println("Thread 2 is Completed");
        };


        new Thread(runnable).start();
        new Thread(runnable1).start();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Total Count : " + sharedCounter1.getCounter());
    }
}
