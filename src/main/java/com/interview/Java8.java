package com.interview;

import java.util.Arrays;
import java.util.List;

public class Java8 {

     public static void main(String[] args) {

         List<Integer> list = Arrays.asList(1, 2, 3, 4, 5,6,7);
         list.stream().filter(e -> e % 2 == 0).forEach(System.out::println);

         String nonRepeatedChar= "abcdefabcdef";
    }


    public  String nonRepeatedChar(String str) {
         List<String> list = Arrays.asList(str.split(""));
            //list.stream().filter()
        return str;
    }
}
