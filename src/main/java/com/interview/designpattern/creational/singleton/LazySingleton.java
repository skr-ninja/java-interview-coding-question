package com.interview.designpattern.creational.singleton;

public class LazySingleton {
    public static LazySingleton INSTANCE = new LazySingleton();

    private LazySingleton() {
    }

    public static LazySingleton getInstance() {
        if(INSTANCE==null) {
            INSTANCE = new LazySingleton();
        }
        return INSTANCE;
    }

   // Downside:
   // Not thread-safe unless synchronized.
}
