package com.interview.array;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class InterviewTest {


    public static void main(String[] args) {

        String str = "swiyksss";

        Character ch = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst().orElse(null);

        System.out.println(ch);


        //==================================================

        Character ch1 = str.chars().mapToObj(ch2->(char)ch2)
                 .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream().filter(e->e.getValue()>1)
                .map(Map.Entry::getKey)
                .findFirst().orElse(null);

        System.out.println(ch1);


        List<String> list = Arrays.asList("Sunil", "Rahul", "Mary", "James", "Sunil", "Richerd", "James");


        Map<String,Long> map = list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(map);

        String str1 = "Sunil kumar Rathour";


        Map<Character,Long> map1=  str1.chars()
                .filter(ch2->!Character.isWhitespace(ch2))
                .mapToObj(ch2->(char)ch2)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        System.out.println(map1);


        List<String> words = Arrays.asList("apple", "bat", "ball", "cat", "elephant", "dog");

        Map<Integer,List<String>> theirByLength = words.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(theirByLength);


        List<Integer> list1 = Arrays.asList(1, 2, 3, 4);
        List<Integer> list2 = Arrays.asList(5, 6, 7, 8,3,4,5);

       double avarage = Stream.concat(list1.stream(), list2.stream())
                .distinct()
                .mapToInt(Integer::intValue).average()
                       .orElse(0);
        System.out.println(avarage);

        List<Integer> list3 = Arrays.asList(10, 40, 90, 100,35,79);

        int secondHighest =list3.stream()
                .sorted(Comparator.comparing(Integer::intValue).reversed()).skip(1).findFirst().get();
        System.out.println(secondHighest);


        Map<String,Integer> map2= words.stream().collect(Collectors.toMap(Function.identity(),String::length));

        System.out.println(map2);

        List<Integer> list4 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Map<Boolean,List<Integer>> map3= list4.stream().collect(Collectors.partitioningBy(e -> e % 2 == 0));
        System.out.println(map3);
    }
}
