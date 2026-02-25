package com.interview.stream.ZeroToHero;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class WordFrequency {

    public static void main(String[] args) {

        String word = "Java is famous java programming programming language";

        Map<String, Long> map = Arrays.stream(word.split(" "))
                .collect(Collectors.groupingBy(String::toLowerCase, Collectors.counting()));

        System.out.println(map);
    }
}
