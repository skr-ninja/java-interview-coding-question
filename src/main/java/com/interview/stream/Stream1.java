package com.interview.stream;

import java.util.*;
import java.util.stream.Collectors;

public class Stream1 {

    public static void main(String[] args) {

        String str = "hello";
        Map<Character, Long> map = getFrequencyCount(str);
        System.out.println(" ======= "+map);


        List<String> list = Arrays.asList("Sunil","Rahul","Amit","Anil");
             list.stream()
                 .filter(s->s.startsWith("S"))
                 .forEach(System.out::println);

        List<Integer> even= Arrays.asList(1,2,3,4);
        even.stream()
                .filter(s->s%2==0)
                .forEach(System.out::println);


        List<Integer> odd= Arrays.asList(1,2,3,4);
        odd.stream().filter(s->s%2!=0).forEach(System.out::println);

        list.stream().map(String::toUpperCase).forEach(System.out::println);

       char c= getFirstNonRepeatingChar(str);
       System.out.println(c);

        getLongestWordInArray();

        getCountWordsInSentence();
    }

    public static Map<Character, Long> getFrequencyCount(String str) {
        return str.chars()
                .mapToObj(c-> (char)c)
                .collect(Collectors.groupingBy(c->c,Collectors.counting()));
    }


    public static Character getFirstNonRepeatingChar(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }

        return str.chars()
                .mapToObj(c -> (char) c)  // convert int to char
                .collect(Collectors.groupingBy(
                        c -> c,
                        LinkedHashMap::new, // preserve insertion order
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }



    public static void getLongestWordInArray () {
        List<String> list= Arrays.asList("hello","Hello Sunil Kumar Rathour","hello","world");

       String longest= list.stream().max(Comparator.comparing(String::length)).orElse("");

       System.out.println("=========="+longest);
    }

    public  static void getCountWordsInSentence(){
        String str = "java is funny language";

        long count = Arrays.stream(str.split("")).count();

        System.out.println(count);
    }
}
