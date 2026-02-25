package com.interview.java8;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamTest2Main {

    public static void main(String[] args) {


        // even List
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        list.stream().filter(e -> e % 2 == 0).forEach(System.out::println);

        List<Integer>evenList = list.stream().filter(e -> e % 2 == 0).collect(Collectors.toList());

        System.out.println(evenList);

        List<String>strLst= Arrays.asList("abc","def","ghi","jkl","ade");
        List<String> upList=  strLst.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(upList);

        long count =strLst.stream().filter(s->s.startsWith("a")).count();

        System.out.println(count);

        strLst.stream().filter(s->s.startsWith("a")).forEach(System.out::println);


        List<Integer> integersList = Arrays.asList(2,4,6,8);
        List<Integer> squareList= integersList.stream().map(i->i*i).toList();
        System.out.println(squareList);

        long total =integersList.stream().mapToInt(i->i).sum();

        System.out.println(total);

        List<Integer> numbers = Arrays.asList(4, 8,5,7, 24, 9, 6);

        Optional<Integer> sum = numbers.stream().filter(number -> number > 10).sorted().findFirst();
        if(sum.isPresent()){
            System.out.println("=====" + sum.get());

        }

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

        List<String> sortByLength = names.stream().sorted(Comparator.comparing(String::length)).toList();
        System.out.println(sortByLength);


        List<String> namesList = Arrays.asList("Alice", "Bob", "Anna", "Charlie", "David");

      Map<String, List<String>> map1 = namesList.stream()
                .collect(Collectors.groupingBy(name->name.substring(0,1).toUpperCase()));
        System.out.println(map1);




        Map<String,List<String>> map = new HashMap<>();
        for(String name:namesList){
            String firstLetter = name.substring(0, 1).toUpperCase();

                 if(!map.containsKey(firstLetter)){
                     List<String> list1 = new ArrayList<>();
                     list1.add(name);
                     map.put(firstLetter,list1);
                 }
                 else{
                     map.get(firstLetter).add(name);
                 }



              }





        System.out.println(map);




        List<Integer> numbersPartition = Arrays.asList(1, 2, 3, 4, 5, 6);

        Map<Boolean, List<Integer>> map2 = numbersPartition
                .stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println(map2);



        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5, 6)
        );


       List<Integer> listData = listOfLists.stream().flatMap(Collection::stream).toList();

       System.out.println(listData);


        List<String> names1 = Arrays.asList("Alice", "Bob", "Charlie", "David");

        String maxLength = names1.stream().sorted().max(Comparator.comparing(String::length)).get();

        System.out.println(maxLength);


        AtomicInteger counter = new AtomicInteger(-2);

        List<Integer> numList = Stream.generate(()-> counter.addAndGet(2)).limit(10).toList();

       System.out.println(numList);

       List<Integer> numList2 = Stream.iterate(0, n -> n + 2).limit(10).toList();

       System.out.println(numList2);


        List<Integer> numbersProduct = Arrays.asList(1, 2, 3, 4);

        Optional<Integer> product = numbersProduct.stream().reduce((a,b)->a*b);

        System.out.println(product.get());


        List<Integer> num3 = Arrays.asList(1, 2, 2, 3, 4, 4, 5);

        List<Integer> disElement= num3.stream().distinct().collect(Collectors.toList());

        System.out.println(disElement);


        List<String> names2 = Arrays.asList("Anna", "Bob", "Alice", "Otto", "Eve", "Dad", "Level");

        List<String> firstandLastcharSameList = names2
                                              .stream().filter(name->{
                                                  char firstChar = name.charAt(0);
                                                  char lastChar = name.charAt(name.length()-1);

                                           return Character.toUpperCase(firstChar) == Character.toUpperCase(lastChar);
                }).toList();


        System.out.println(firstandLastcharSameList);

    }
}
