package com.interview.designpattern.creational.singleton;

import java.lang.reflect.Constructor;

public class LazyLoadedSingleTon {

    private LazyLoadedSingleTon() {
        if (Holder.instance != null) {

            throw new IllegalStateException("Can not create duplicate instance");
        }
    }

    public static class Holder {
        public static LazyLoadedSingleTon instance = new LazyLoadedSingleTon();
    }

    public static LazyLoadedSingleTon getInstance() {
        return Holder.instance;
    }

    public void print() {
        System.out.println("LazyLoadedSingleTon :" +Holder.instance.hashCode());
    }

    public static void main(String[] args) throws NoSuchMethodException {
        LazyLoadedSingleTon instance = LazyLoadedSingleTon.getInstance();
        instance.print();

        LazyLoadedSingleTon instance1 = LazyLoadedSingleTon.getInstance();
        instance1.print();


        Constructor<LazyLoadedSingleTon> ctr= LazyLoadedSingleTon.class.getDeclaredConstructor();
        ctr.setAccessible(true);

        try {
            LazyLoadedSingleTon lazyLoadedSingleTon = ctr.newInstance();
            lazyLoadedSingleTon.print();
        }catch (Exception e) {
            e.printStackTrace();
        }


    }
}
