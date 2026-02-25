package com.interview.stream.ZeroToHero;

import java.util.Arrays;
import java.util.List;

public class MinAndMaxStream {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);

        int min = list.stream().min(Integer::compareTo).get();
        int max = list.stream().max(Integer::compareTo).get();

        System.out.println(min);
        System.out.println(max);


        long countNumber = list.stream().filter(x-> x>4).count();
        System.out.println(countNumber);

    }
}
