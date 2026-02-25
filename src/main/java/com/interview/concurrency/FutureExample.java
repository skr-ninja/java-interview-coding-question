package com.interview.concurrency;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.IntStream;

public class FutureExample {
    public static void main(String[] args) throws InterruptedException, ExecutionException {

        // Step 1: Create a pool with 3 threads

        ExecutorService executorService = Executors.newFixedThreadPool(3);

        // Step 2: Create 3 callable tasks (each returns a result)

        Callable<String> callable1 = () -> {

            Thread.sleep(1000);
            return "Pizza is ready by "+Thread.currentThread().getName();
        };


        Callable<String> callable2 = () ->{
            Thread.sleep(1000);

            return "Burger is ready by "+Thread.currentThread().getName();
        };

        Callable<String> callable3 = () ->{
            Thread.sleep(1000);
            return "Samosa is ready by "+Thread.currentThread().getName();
        };


        // Step 3: Submit all tasks together
       List<Callable<String>> tasks = new ArrayList<>();
        tasks.add(callable1);
        tasks.add(callable2);
        tasks.add(callable3);

        List<Future<String>> futureTasks = executorService.invokeAll(tasks);

        // Step 4 : Collect the result
        for (Future<String> future : futureTasks) {
           System.out.println("Result: " + future.get());
        }

        executorService.shutdown();


        //====================================================================================


        ExecutorService executorService2 = Executors.newFixedThreadPool(3);
        Callable<Integer> task1 = ()-> IntStream.rangeClosed(0,100).sum();
        Callable<Integer> task2 = ()-> IntStream.rangeClosed(101,199).sum();
        Callable<Integer> task3 = ()-> IntStream.rangeClosed(200,300).sum();

        List<Callable<Integer>>taskList = Arrays.asList(task1,task2,task3);

        List<Future<Integer>> futureTasks1 = executorService2.invokeAll(taskList);

        int total = 0;
        for (Future<Integer> future1 : futureTasks1) {
             total += future1.get();
        }

        System.out.println("Total SUM: " + total);

        executorService2.shutdown();
    }
}
