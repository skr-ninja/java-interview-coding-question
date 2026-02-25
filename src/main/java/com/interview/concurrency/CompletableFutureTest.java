package com.interview.concurrency;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureTest {


    public static void main(String[] args) {


        // Used When don't want to return
       //==========================runAsync===============================
        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            System.out.println("Task is running in background");

            try{
            Thread.sleep(1000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
            System.out.println("Task is completed");

        });
        System.out.println("Main thread free...");
        future.join();  // waits till task completes


        //=============================supplyAsync==========================

        CompletableFuture<String> future1 =CompletableFuture.supplyAsync(()->{
             System.out.println("Fetching Data ....");
            return "Data Fetched";
        });

      String result=  future1.join();

        System.out.println("Main thread free...: "+result);



        //==============================ThenApply=========================================

        CompletableFuture<Integer> future3 = CompletableFuture.supplyAsync(() -> 5).thenApply(n -> n * n);

        System.out.println(future3.join());
    }



}
