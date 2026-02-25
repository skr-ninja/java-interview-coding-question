package com.interview.concurrecny;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ForkJoinPool;

public class CompleteFutureTest {

    public static void main(String[] args) {

        // then compose
        // one task  depends on the result of another

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(()->5)
                .thenCompose(num -> CompletableFuture.supplyAsync(()->num*2));
        System.out.println(future.join());


        CompletableFuture<String> result =getUserIdAsync().thenCompose(id->getUserNameAsync(id));

        result.thenAccept(System.out::println).join();

        //=====================================================
        // all of
         //=============================================


        CompletableFuture<Void> task1 = CompletableFuture.runAsync(()->System.out.println("Task1"));
        CompletableFuture<Void> task2 = CompletableFuture.runAsync(()->System.out.println("Task2"));
        CompletableFuture<Void> task3 = CompletableFuture.runAsync(()->System.out.println("Task3"));
        CompletableFuture<Void> task4 = CompletableFuture.runAsync(()->System.out.println("Task4"));
        CompletableFuture<Void> task5 = CompletableFuture.runAsync(()->System.out.println("Task5"));

        CompletableFuture.allOf(task1, task2, task3, task4, task5).join();


        // RunAsync -> no return value ->  Fire And Forgot work
        // SupplyAsync -> Run Async with return value ->  Background Computation
        // thenApply ->  Transform result with return value -> modify the output
        // thenAccept -> Consume result no return value -> for print ,log,
        // thenRun ->   Run Next Task ->



        ForkJoinPool pool = new ForkJoinPool(
                Runtime.getRuntime().availableProcessors(),  // parallelism
                ForkJoinPool.defaultForkJoinWorkerThreadFactory,
                null, true  // async mode (FIFO)
        );

    }


    public static CompletableFuture<Integer> getUserIdAsync() {
        return CompletableFuture.supplyAsync(()->30);
    }

    public static CompletableFuture<String> getUserNameAsync(int userId) {

        return CompletableFuture.supplyAsync(()->"User Id : "+userId);
    }
}
