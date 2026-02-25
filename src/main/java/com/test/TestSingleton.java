package com.test;

public class TestSingleton {

    public static TestSingleton TEST_INSTANCE;

    private TestSingleton() {}


    public static TestSingleton getInstance() {

        if (TEST_INSTANCE == null) {
            TEST_INSTANCE = new TestSingleton();
        }
        return TEST_INSTANCE;
    }

}
