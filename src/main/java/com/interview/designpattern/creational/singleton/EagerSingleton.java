package com.interview.designpattern.creational.singleton;

public class EagerSingleton {
    public static final EagerSingleton INSTANCE = new EagerSingleton();

    private EagerSingleton() {}

    public static EagerSingleton getInstance() {
        return INSTANCE;
    }


    public static void main(String[] args) {

        EagerSingleton singleton = EagerSingleton.getInstance();
    }
}
