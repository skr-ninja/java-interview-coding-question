package com.interview.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadExample {

    public static void main(String[] args) throws InterruptedException {

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.submit(() -> {

            for (int i = 0; i < 10; i++) {
                int taskId = i;
                System.out.println("Task : " + taskId + " Task is running on : " + Thread.currentThread().getName());

            }
        });

        executorService.shutdown();


    }
}
