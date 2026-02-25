package com.interview.stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

record Emp(String name, int age, String department, double salary) {
}

record Emp1(String firstName, String lastName, String email) {
}

record Emp2(String department, double salary) {
}

class Test1 {
    public static void main(String[] args) {


        //Filter a list of strings containing a substring and sort in reverse

        List<String> list = Arrays.asList("apple", "banana", "papaya", "orange");

        List<String> compList = list.stream()
                .filter(s -> s.contains("app"))
                .sorted(Comparator.reverseOrder()).toList();

        System.out.println(compList.toString());

        List<Integer> intList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Integer, Integer> result = intList
                .stream()
                .collect(Collectors.toMap(Function.identity(), n -> n * n));

        System.out.println(result);

        List<String> listOfString = Arrays.asList("sunil","ravi","tarun","reetika","karan");

        Map<Integer,List<String>> lenthOfMap= listOfString.stream().collect(Collectors.groupingBy(String::length));

        System.out.println(lenthOfMap);


        List<Integer> a1 = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> a2 = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        double average = Stream.concat(a1.stream(),a2.stream())
                .distinct()
                .mapToInt(n -> n)
                .average().orElse(0);

        System.out.println(average);

        List<Integer> even = a1.stream().filter(e-> e%2==1).toList();
        System.out.println(even);


        List<Integer> list1 = Arrays.asList(40,50,70,90,40,43);

           int secondHighest = list1
                                    .stream()
                                    .distinct()
                                    .sorted(Comparator.reverseOrder())
                                    .skip(1)
                                    .findFirst().get();

           System.out.println(" Second Highest "+secondHighest);


           Map<Boolean,List<Integer>> evenOdd = a1.stream().collect(Collectors.partitioningBy(e->e%2==0));

           System.out.println(evenOdd);


           Map<Character,Long> countOccurance =listOfString
                   .stream()
                   .flatMap(a ->a.chars().mapToObj(c-> (char)c ))
                   .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        // System.out.println(countOccurance);


        countOccurance.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));


        String s= "Sunil Kumar Rathour";

        Map<Character, Long> characterLongMap =s.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        System.out.println(characterLongMap);

        List<String> listStr = Arrays.asList("apple","banana", "banana","apple", "papaya", "orange");

        Map<String,Long> findLongest = listStr.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        System.out.println(findLongest);


        // First Non Repeated Char

        String nonRepeated = "Sunil Kumar Rathour";

        Character character = nonRepeated
                .chars()
                .mapToObj(c-> (char)c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e-> e.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst().get();
        System.out.println(character);



        HashMap<Character,Integer> characterIntegerHashMap =new LinkedHashMap<>();
        for(char c:nonRepeated.toCharArray()){
            characterIntegerHashMap.put(c, characterIntegerHashMap.getOrDefault(c,0)+1);
        }

        System.out.println(characterIntegerHashMap);

        // first Non repeated Char
        char firstChar = '\0';
        for (Map.Entry<Character, Integer> entry : characterIntegerHashMap.entrySet()) {
            if (entry.getValue()==1){
                firstChar = entry.getKey();
                break;
            }

        }
        
        System.out.println("first Non repeated  : " +firstChar);

        for(Map.Entry<Character,Integer> entry:characterIntegerHashMap.entrySet()){

            if(entry.getValue() > 1){
                firstChar = entry.getKey();
                break;
            }
        }

        System.out.println(" First Repeated : "+firstChar);


        // Convert List to Map with length

        Map<String, Integer> convertListToMap= listOfString.stream().collect(Collectors.toMap(Function.identity(),String::length));

        System.out.println("convertListToMapwith lenght :  "+convertListToMap);


        // Sum of prime Numbers
        List<Integer> sumOfPrimeNumbers = Arrays.asList(5,4,3,2,1,7,9,0,0);

        List<String> ss= new ArrayList<>();

        Map<String, Integer>map = new HashMap<>();

       // NavigableSet<Integer> treeSet = new TreeSet<>(sumOfPrimeNumbers);

        int sum=sumOfPrimeNumbers
                .stream()
                .filter(n -> n > 1 && IntStream.rangeClosed(2,(int) Math.sqrt(n)).allMatch(num -> n % num !=0))
                .mapToInt(Integer::intValue).sum();
         System.out.println(sum);


         String str = "sunil Kumar Rathour";

         Character character1 = str
                               .chars()
                               .mapToObj(ch->(char)ch)
                               .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                               .entrySet()
                               .stream()
                               .filter(entry->entry.getValue()>1)
                               .map(Map.Entry::getKey)
                               .findFirst().orElse(null);


         System.out.println("======counting====="+character1);


         HashMap<Character,Integer>hashMap =new HashMap<>();
         for (char c : str.toCharArray()) {
             hashMap.put(c,hashMap.getOrDefault(c,0)+1);
         }

         System.out.println("================="+hashMap);

    }




}