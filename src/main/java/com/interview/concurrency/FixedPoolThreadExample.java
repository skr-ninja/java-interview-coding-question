package com.interview.concurrency;


import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FixedPoolThreadExample {

    public static void main(String[] args) {

        // Step 1: Create a manager with 3 worker threads
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        HashMap<String, String> map = new HashMap<>();

        // Step 2: Give 10 tasks to the manager
        for (int i = 0; i < 10; i++) {
            int TaskId = i;
            executorService.submit(()->{
                System.out.println("Task ID " +TaskId + " executed by " + Thread.currentThread().getName());
                map.put(Thread.currentThread().getName(), "Task ID "+TaskId);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });

        }

        // Step 3: Tell the manager “no more tasks coming”
        executorService.shutdown();
    }
}
