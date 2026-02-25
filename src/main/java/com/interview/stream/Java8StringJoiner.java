package com.interview.stream;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Java8StringJoiner {

    public static void main(String[] args) {

        StringJoiner joiner = new StringJoiner(" I Love Java ");
        joiner.add("a");
        joiner.add("b");
        joiner.add("c");
        joiner.add("d");
        joiner.add("e");
        joiner.add("f");


        System.out.println(joiner.toString());


        StringJoiner joiner2 = new StringJoiner(",","[","]");
        joiner2.add("Sunil");
        joiner2.add("Karan");
        joiner2.add("Reetika");

        System.out.println(joiner2.toString());


        List<String> list = Arrays.asList("A", "B", "C", "D", "E", "F", "G");
        String stringJoiner = list.stream().collect(Collectors.joining(","));
        System.out.println(stringJoiner);

        //Predicate


    }
}
