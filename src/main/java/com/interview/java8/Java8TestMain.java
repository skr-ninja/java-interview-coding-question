package com.interview.java8;

import java.util.Random;

public class Java8TestMain {


    public static void main(String[] args) {


        Predicate<String> stringPredicate = s -> s.length() > 5;

        System.out.println(stringPredicate.test("abcsss"));

        Predicate<Integer> evenPredicate = i -> i % 2 == 0;

        System.out.println(evenPredicate.test(4));


        Consumer<String> stringConsumer = s-> System.out.println(s);

        stringConsumer.accept("abcsss");


        Supplier<String> stringSupplier = () -> "abcsss";

        System.out.println(stringSupplier.get());


        Supplier<Integer> randomValue = () -> new Random().nextInt();

        System.out.println(randomValue.get());


        Function<String ,String> function =  String::toUpperCase;

        System.out.println(function.apply("abcsss"));


        BiFunction<String, Integer, String> biFunction =  (a,b) -> a+b;

        System.out.println(biFunction.apply("abcsss", 5));
    }
}
