package com.optional;

import java.util.*;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OptionalMain {

    public static void main(String[] args) throws Exception {

        Optional<String> optional = Optional.empty();

        optional.ifPresent(System.out::println);


        String value = null;

        Optional.ofNullable(value).map(String::toUpperCase).ifPresent(System.out::println);

        Callable<Integer> task = () -> 10 * 10;

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<Integer> future = executor.submit(task);
        System.out.println(future.get());
        executor.shutdown();


        Runnable runnable = ()->{
            System.out.println(Thread.currentThread().getName());
        };


        char start = '0'/'0';
        char end = 'd';

        for (int i = start; i <= end; i++) {
            System.out.println(i);
        }


        List<Integer> numbers = Arrays.asList(1, 2, 2, 4, 5, 5, 50, 8, 8, 10);

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = numbers.stream().filter(s -> !seen.add(s)).collect(Collectors.toSet());


        System.out.println("===duplicate===" + duplicates);

        //numbers.stream().max(Integer::compareTo).ifPresent(System.out::println);

       // Collections.sort(numbers);

        //System.out.println(numbers.get(numbers.size() - 1));

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) > max ) {
                max = numbers.get(i);
            }
        }

        System.out.println("====Max======"+max);

        String str = "swiss";



       Map.Entry<Character,Long> ch=  str.chars()
                 .mapToObj(value1 -> (char)value1)
                 .collect(Collectors.groupingBy(Function.identity(),
                         LinkedHashMap::new,Collectors.counting()))
                         .entrySet().stream().filter(entry -> entry.getValue() ==1).findFirst().get();


         System.out.println(ch);


      int factorial = factorial(5);

      System.out.println(factorial);

      int fact =5; // 2X3X4X5;
        int factorial2 = 1;
      for(int i =2; i<=fact;i++){
          factorial2 = factorial2*i;
      }
      System.out.println(factorial2);


      int number = 12345;

      System.out.println(sumOfDigits(number));
    }


   public static int factorial(int n) {
       if (n<=1) return 1;
      return  n * factorial(n-1);

    }

    public static int sumOfDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum = sum + n % 10;
            n = n / 10;
        }
        return sum;
    }
}
