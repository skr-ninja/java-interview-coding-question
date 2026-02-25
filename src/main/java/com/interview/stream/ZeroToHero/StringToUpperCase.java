package com.interview.stream.ZeroToHero;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringToUpperCase {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("Sunil","Rahul","Mohan","Seeta","Geeta","f","g","h");

        List<String> upperCaseList = list.stream().map(x->x.toUpperCase()).collect(Collectors.toList());


        System.out.println(upperCaseList);
    }
}
