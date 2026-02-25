package com.interview.stream.ZeroToHero;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DuplicateElementInList {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2,6,4,7,6,7,8,9,9,9,9,4,6,9);

        List<Integer> duplicateList = numbers
                                        .stream()
                                        .collect(Collectors.groupingBy(n->n,Collectors.counting()))
                                        .entrySet()
                                        .stream()
                                        .map(Map.Entry::getKey)
                                        .toList();

        System.out.println(duplicateList);

    }
}
