package com.interview.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CachedThreadPoolExample {

    public static void main(String[] args) {

        ExecutorService executorService = Executors.newCachedThreadPool();
        executorService.submit(() -> {

            for (int i = 0; i < 10; i++) {
                int TaskId = i;
                System.out.println(" Task id is " + TaskId + " and it is " + Thread.currentThread().getName());
            }
        });
        executorService.shutdown();
    }
}
