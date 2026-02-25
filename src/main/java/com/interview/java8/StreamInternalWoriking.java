package com.interview.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamInternalWoriking {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        IntStream.range(1,10)
                .forEach(i -> System.out.println(Thread.currentThread().getName() +  ":" +i + " "));


        IntStream.range(1,10).parallel()
                .forEach(i -> System.out.println(Thread.currentThread().getName() +  ":" +i + " "));



               list.stream()
                .collect(Collectors.partitioningBy(e -> e % 2 == 0))
                .entrySet()
                .stream()
                .map(e -> (e.getKey() ? "Even" : "Odd") + e.getValue())
                .forEach(System.out::println);





        Map<String, List<Integer>> result = list.stream()
                .collect(Collectors.partitioningBy(e -> e % 2 == 0))
                .entrySet()
                .stream()
                .collect(Collectors.toMap(
                        e -> e.getKey() ? "Even" : "Odd",
                        Map.Entry::getValue
                ));

        System.out.println(result);
// Output: {Even=[2, 4, 6], Odd=[1, 3, 5]}



    }
}
