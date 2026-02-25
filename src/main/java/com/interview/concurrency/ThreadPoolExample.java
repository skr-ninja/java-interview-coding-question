package com.interview.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolExample {

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        for (int i = 0; i < 10; i++) {
            int taskId = i;
            executorService.submit(()->{
                System.out.println("Task id: " + taskId  +"Executed by: " + Thread.currentThread().getName());
            });
        }

        executorService.shutdown();
    }
}
