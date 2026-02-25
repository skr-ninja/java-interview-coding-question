package com.interview.array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateFinder {


    public static <T> Set<T> findDuplicates(T[] array) {

        Set<T> duplicates = new HashSet<>();

        return Arrays.stream(array).filter(duplicate -> !duplicates.add(duplicate)).collect(Collectors.toSet());
    }

    public static void main(String[] args) {

        Integer[] arr ={1, 2, 2, 3, 5, 6, 3, 8, 9, 11,11};


        System.out.println(findDuplicates(arr));
    }
}
