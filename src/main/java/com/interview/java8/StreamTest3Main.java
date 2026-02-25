package com.interview.java8;

import java.util.*;
import java.util.stream.Collectors;

public class StreamTest3Main {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("sunil", "sachin", "ravi", "suresh");

        long nameCount = names.stream().filter(name->name.startsWith("s")).count();
        System.out.println("======Start With 's'====== : "+nameCount);


        List<String> names2 = names.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList());

        System.out.println("======names2====== : "+names2);


        List<Integer> numbersLisr = Arrays.asList(5,5,5,3);

        OptionalDouble avarage = numbersLisr.stream().mapToInt(Integer::intValue).average();
        System.out.println(avarage);

        List<String> words = Arrays.asList("apple","sunil", "bat", "car", "elephant", "dog");

        Map<Integer, List<String>> map = words.stream()
                            .collect(Collectors.groupingBy(String::length));


        System.out.println(map);


        List<Integer> numbers= Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        Map<Boolean,List<Integer>>numList= numbers.stream().collect(Collectors.partitioningBy(n->n%2==0));

        System.out.println(numList);


        List<Integer> duplicateList= Arrays.asList(1,2,4,2,4,3,2,1,3,4,5,6,7,8,9,10);


        // Using By Grouping And Filter

        // Step first :

        Map<Integer,Long> counts = duplicateList
                                .stream()
                                .collect(Collectors.groupingBy(n->n,Collectors.counting()));

        System.out.println(counts);


        List<Integer> duplicateList2= counts.entrySet().stream()
                .filter(e -> e.getValue()>1).map(Map.Entry::getKey).toList();

        System.out.println(duplicateList2);


        //
        Set<Integer>seen = new LinkedHashSet<>();

        List<Integer> list = duplicateList.stream().filter(n -> !seen.add(n)).toList();
        System.out.println(list);


        List<Integer> list2 = duplicateList.stream().filter(number -> Collections.frequency(duplicateList, number) > 1).distinct().toList();

        System.out.println(list2);


        Optional<Integer> secondHighstNumber= duplicateList.stream().sorted(Collections.reverseOrder()).skip(1).findFirst();

        System.out.println(secondHighstNumber.get());


        String joining = names.stream().collect(Collectors.joining(", "));

        System.out.println(joining);


    }
}
