package com.interview.stream;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Stream.concat;

public class Java8HashMapMergeWithSameKey {

    public static void main(String[] args) {

        HashMap<String, Integer> map1 = new HashMap<>();
        map1.put("Math", 42);
        map1.put("English", 35);
        map1.put("Physics", 57);
        map1.put("Chemistry", 40);
        map1.put("History", 90);

        Map<String, Integer> map2 = new HashMap<>();
        map2.put("Math", 42);
        map2.put("English", 35);
        map2.put("History", 60);

        HashMap<String, Integer> map3 = new HashMap<>(map1);

        map2.forEach((k, v) -> map3.merge(k, v, Integer::sum));


        System.out.println(map3);



        Map<String, Integer> usingStream = Stream
                .concat(map1.entrySet().stream() ,map2.entrySet().stream())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, Integer::sum));

        System.out.println(usingStream);


        Map<String,Integer> usingFlatMap=
                    Stream.of(map1,map2)
                            .flatMap(map->map.entrySet().stream())
                            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, Integer::sum));

        System.out.println(usingFlatMap);




    }
}
