package com.interview.wildcard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WildCardTest {

    public static void main(String[] args) {

        List<String> argList = Arrays.asList("Sunil","Reetika","Karan","Tarun");
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        printList(numbers);
        printList(argList);

        printListForGeneric(numbers);

        List<Number>list = new ArrayList<>();
        printListLowerBound(list);
    }

    public static void printListLowerBound(List<? super Integer> numbers) {
         numbers.add(10);
         numbers.add(20);
         numbers.add(30);
         System.out.println(numbers);


         System.out.println(add(5,10));
    }

    public static void  printListForGeneric(List<? extends Number> list) {
        int sum = 0;
        for (Number number : list) {
            sum = sum+number.intValue();
        }

        System.out.println(sum);
    }

  // Wild Card (You don't what is store in this container)
    public static void printList (List<?> list) {
          for (Object o : list) {
              System.out.println("========"+o);
          }

    }

   // Best way
    public static int add(int a, int b) {
         return a+b;
    }
    // don't use this type this (break the kiss principal Keep it simple - stupid )
    public static int add1(int a, int b) {
        return (int) Math.pow(a+b,1);
    }
}


