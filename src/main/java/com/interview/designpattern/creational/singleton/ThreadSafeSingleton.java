package com.interview.designpattern.creational.singleton;

public class ThreadSafeSingleton {

    public static ThreadSafeSingleton INSTANCE;

    private ThreadSafeSingleton() {
    }

    public static ThreadSafeSingleton getInstance() {

        synchronized (ThreadSafeSingleton.class) {
            if (INSTANCE == null) {
                INSTANCE = new ThreadSafeSingleton();
            }
        }
        return INSTANCE;
    }

   // Downside:
   // Slower due to method-level lock.
}
