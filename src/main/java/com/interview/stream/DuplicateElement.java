package com.interview.stream;

import java.util.*;
import java.util.stream.Collectors;


public class DuplicateElement {
    public static void main(String[] args) {
        List<String> strList = List.of("Apple","Banana","Apple", "Banana");

        Set<String>duplicateElement= strList.stream().collect(Collectors.groupingBy(s->s,
                                       Collectors.counting()))
                                       .entrySet().stream()
                                       .filter(e->e.getValue()>1)
                                       .map(e-> e.getKey())
                     .collect(Collectors.toSet());

        System.out.println(duplicateElement);

        Set<String> uniqueList1 = strList.stream().collect(Collectors.groupingBy(s -> s, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue()>1)
                .map(e -> e.getKey())
                .collect(Collectors.toSet());


        String str ="swiss";
        HashMap<Character,Integer> characterIntegerHashMap = new LinkedHashMap<>();
        for (char s1 : str.toCharArray()) {
            characterIntegerHashMap.put(s1, characterIntegerHashMap.getOrDefault(s1,0)+1);
        }
      System.out.println(characterIntegerHashMap);

        for(Map.Entry<Character,Integer> entry : characterIntegerHashMap.entrySet()){

            if(entry.getValue()>1){
                System.out.println("Repeated :   "+entry.getKey() + " " + entry.getValue());
                //break;
            }
            if (entry.getValue() == 1) {
                System.out.println("Non Repeated : "+entry.getKey() + " " + entry.getValue());
                break;
            }
        }


        // Using Stream

        Character NonRepeatedChar =  str.chars()
                                    .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue()==1)
                .map(entry->entry.getKey())
                .findFirst()
                .orElse(null);

        System.out.println(NonRepeatedChar);

        List<String> nameList= Arrays.asList("sunil","arun","tarun","reetika","karan");
       String joining=  nameList.stream().collect(Collectors.joining("-"));
       System.out.println(joining);


        List<String> sentences = List.of("I love Java", "Java is powerful");





       Map<Integer,Long>  countOfWordLength= nameList
                                              .stream()
               .collect(Collectors.groupingBy(String::length,Collectors.counting()));

       System.out.println(countOfWordLength);


        List<String> words = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                .collect(Collectors.toList());

        System.out.println(words);

        // =====================================================


        Character character1 = str.chars()
                               .mapToObj(c->(char)c)
                               .collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()))
                             .entrySet()
                            .stream()
                           .filter(entry->entry.getValue()==1)
                .map(entry->entry.getKey()).findFirst().orElse(null);



        Character ch = str.chars().mapToObj(ch1->(char)ch1)
                .collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry->entry.getValue()>=1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

         System.out.println("=======ch================"+ch);
    }
}
