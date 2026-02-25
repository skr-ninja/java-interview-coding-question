package com.interview.designpattern.creational.singleton;

public class SingletonTest {


    private SingletonTest(){}

    private static class  Holder{
        private static SingletonTest INSTANCE = new SingletonTest();
    }

    public static SingletonTest getInstance(){

        return Holder.INSTANCE;
    }


    public static void main(String[] args) {

        SingletonTest singletonTest = SingletonTest.getInstance();
        SingletonTest singletonTest1 = SingletonTest.getInstance();
        System.out.println(singletonTest);
        System.out.println(singletonTest1);
    }

}
