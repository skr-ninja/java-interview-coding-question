package com.test3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Test5 {

    public void print(Object s) {
        System.out.println("=====Print object====");
    }

    public void print(String s) {
        System.out.println("=====Print string====");
    }

    public static void main(String[] args) {

        Test5 test5 = new Test5();
         test5.print("");

         System.out.println(10+20+"30"+40+50);


        Collection<String> collection = new ArrayList<>();

        Collections.addAll(collection, "a", "b", "c");
    }
}
