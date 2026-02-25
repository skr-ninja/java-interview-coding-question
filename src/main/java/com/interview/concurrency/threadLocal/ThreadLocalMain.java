package com.interview.concurrency.threadLocal;

public class ThreadLocalMain {

    public static void main(String[] args) {

        ThreadLocal<Long> threadLocal = new ThreadLocal<>();

        Long userId = 10001L;
        Long userId2 = 10002L;


        Thread thread1 = new Thread(() -> {

            System.out.println("Starting thread1 from userId: "+userId);
            threadLocal.set(userId);

            // completed the thread
            threadLocal.remove();

            System.out.println("Finished thread1 from userId: "+threadLocal.get());

        });

        Thread thread2 = new Thread(() -> {
            System.out.println("Starting thread2 from userId: "+userId2);
            threadLocal.set(userId2);

            threadLocal.remove();

            System.out.println("Finished thread2 from userId: "+threadLocal.get());
        });

        thread1.start();
        thread2.start();


        //================================================================


        InheritableThreadLocal<Long> threadLocalInheritable = new InheritableThreadLocal<>();

         Thread thread3 = new Thread(() -> {

             threadLocalInheritable.set(12444343345L);

             Thread thread4 = new Thread(() -> {

                 System.out.println("Starting thread3 from userId: "+threadLocalInheritable.get());
             });
              thread4.start();

         });

         thread3.start();
    }
}
