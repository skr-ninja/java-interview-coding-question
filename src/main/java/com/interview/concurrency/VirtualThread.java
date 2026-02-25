package com.interview.concurrency;

public class VirtualThread {

    public static void main(String[] args) {

         int numberOfThread= 10000;
         Runnable runnable = ()->{

             String name = "instagram";

             try {
                 System.out.println("Fetching data : "+name);
                 Thread.sleep(5000);
             } catch (InterruptedException e) {
                 throw new RuntimeException(e);
             }
         };

         for(int i=0;i<numberOfThread;i++){
          //Thread thread= new Thread(runnable);
             Thread thread= Thread.ofVirtual().unstarted(runnable);

         // thread.setDaemon(true);
          thread.start();
          System.out.println(String.format("Thread Number: %S", i));
         }

    }
}
