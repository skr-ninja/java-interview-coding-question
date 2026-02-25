package sample4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class SampleTest4 {

    public static void main(String[] args) {

      // Node [] bucketArray;

      // HashMap<Integer, String> map = new HashMap<>();
      // map.put(1, "a");

        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        List<Integer> list = getAllTheNumbersMultiple(numbers);

        System.out.println(list);


        // asking interview question
        // custom Hashmap
        // custom binary trree
        // tictac game
        // query performance tuning
        // jvm memory area
        // what is method refrence in memory area
        // jwt calims // does authrization part of jwt
        // what is minor gc and major gc
        // which cases getting outofmemory
        // how to resolve sloneess api endpoint in microservice how to moniotor


      /*  CustomHashMap<String,Integer> customHashMap = new CustomHashMap();
         customHashMap.put("A", 1);
         customHashMap.put("B", 2);
         customHashMap.put("C", 3);

         System.out.println(customHashMap.get("B"));*/

        SunilHashMap<String,Integer> map = new SunilHashMap<>();
        map.put("one",1);
        System.out.println("SunilHashMap created"+map);

        Map<String,Integer> map2 = new HashMap<>();



    }

    public static List<Integer> getAllTheNumbersMultiple(List<Integer> numbers) {

       //2,4,6,8,10

       List<Integer> list=  numbers.stream()
               .map(n -> n * 2).toList();

     //return   numbers.stream().flatMap(n -> Stream.of(n*2,n*10)).toList();

        return list;
    }
}
