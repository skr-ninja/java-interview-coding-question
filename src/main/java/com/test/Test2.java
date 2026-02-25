package com.test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Test2 {

    public static void main(String[] args) {

      //  {1,1,3,5,2,3}

       // out will be index 3 and value 5

       // List<Integer> list = Arrays.asList(1, 4, 6, 11, 4, 3, 2,1,1);
        List<Integer> list = Arrays.asList(1,1,3,5,2,3);

        int totalSum = 0;

        for ( int num : list){
            totalSum += num;
        }
        int leftSum =0;
        int rightSum =0;

        for (int i = 0; i < list.size(); i++) {
            rightSum= totalSum-leftSum -list.get(i);

            if(leftSum==rightSum){
                System.out.println("index : "+ i + " vale : "+list.get(i));
            }
            leftSum += list.get(i);
        }


        // Given a sentence, find the longest word that has only unique characters using Java 8 streams.

        String input2 = "Developers love coding challenges";

        String result = Arrays.stream(input2.split("\\s+"))
                // filter words that have all unique characters
                .filter(word -> word.length() == word.chars().distinct().count())
                // find the longest one
                .max(Comparator.comparingInt(String::length))
                .orElse("");

        System.out.println("Longest word with unique characters: " + result);


        System.out.println("Longest word with unique characters: " + uniqueLongestWordInString(input2));
    }




     public static String uniqueLongestWordInString (String input) {

        String[] words = input.split(" ");
        Arrays.sort(words, Comparator.comparingInt(String::length));
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(word);
        }
        return result.toString();

     }


}

