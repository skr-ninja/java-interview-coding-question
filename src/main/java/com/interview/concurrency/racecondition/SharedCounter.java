package com.interview.concurrency.racecondition;

import java.util.concurrent.atomic.AtomicInteger;

public class SharedCounter {

    AtomicInteger atomicInteger =new AtomicInteger(0);
    int counter;

    public void increment(){
        atomicInteger.getAndIncrement();
    }

    public int getCounter(){
        return atomicInteger.get();
    }
    public static  void main(String[] args){

        SharedCounter counter = new SharedCounter();


        new Thread(()->{

            for(int i = 0;i<100000;i++){
                counter.increment();
            }
            System.out.println("Thread  Started : "+Thread.currentThread().getName());
        }).start();



          new Thread(()->{
               for(int i = 0;i<100000;i++){
                   counter.increment();
               }
              System.out.println("Thread Started : "+Thread.currentThread().getName());
           }).start();



           try{
             Thread.sleep(2000);
           }catch (InterruptedException e){
               e.printStackTrace();
           }

        System.out.println("Final Counter : "+counter.getCounter());

    }
}
