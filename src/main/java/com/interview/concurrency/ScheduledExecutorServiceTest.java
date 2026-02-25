package com.interview.concurrency;


import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorServiceTest {

    public static void main(String[] args) {

        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(2);
        scheduledExecutorService.schedule(() -> {

            System.out.println( " Task is runs after 3 seconds");
        }, 3, TimeUnit.SECONDS);


        scheduledExecutorService.scheduleAtFixedRate(()->{

            System.out.println( "Repetition Task is runs after 3 seconds");
        },1,2,TimeUnit.SECONDS);


    }
}
