package com.interview.concurrency;

public class MyTask implements Runnable {

    public void run() {
        System.out.println("MyTask run "+Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        MyTask myTask = new MyTask();
        Thread thread = new Thread(myTask);
        thread.start();
        MyTask myTask2 = new MyTask();
        Thread thread2 = new Thread(myTask2);
        thread2.start();

    }
}
