package com.hundred_lamda;

import java.util.ArrayList;
import java.util.List;

public class Lambda100Example {

    public static void main(String[] args) {

        Runnable runnable = ()->System.out.println(Thread.currentThread().getName());
        new Thread(runnable).start();

        List<String> list = new ArrayList<>(List.of("Sunil", "Rahul", "Ashok", "Ram", "Johny", "Roy"));

        list.sort(String::compareTo);
        list.forEach(System.out::println);
    }
}
