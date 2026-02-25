package com.interview.stream.ZeroToHero;

import java.util.Arrays;
import java.util.List;

public class SecondSmallestNumber {


    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(12, 13, 1, 10, 34, 1);

        int secondSmallestNumber= list.stream().sorted().skip(2).findFirst().get();

       // int secondSmallestNumber2 = list.stream().sorted().skip(2).findFirst().get();

        System.out.println(secondSmallestNumber);
    }
}
