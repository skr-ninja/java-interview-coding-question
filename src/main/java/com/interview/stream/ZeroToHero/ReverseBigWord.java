package com.interview.stream.ZeroToHero;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class ReverseBigWord {

    public static void main(String[] args) {


        String str = "Java is a programming language";

        String longestWord = Arrays.stream(str.split(" ")).
                max(Comparator.comparing(String::length)).get();


        StringBuilder longestWordd = new StringBuilder(longestWord).reverse();

        /*char[] chars = longestWord.toCharArray();
        String longestWord2 ="";
         for (char c : chars) {
            longestWord2 = c + longestWord2;
         }*/


        System.out.println(longestWordd);

        String replace = str.replace(longestWord, longestWordd);

        System.out.println(replace);

       /* String result = Arrays.stream(str.split(""))
                .max(Comparator.comparing(String::length))
                .map(words->words
                        .chars()
                        .mapToObj(ch->(char)ch)
                        .st )*/


        // Reverse the longest word using stream

        String reversed = longestWord
                               .chars()
                               .mapToObj(c -> (char) c)
                               .reduce("",(s,c)->c+s,(s1,s2)->s1+s2);

        System.out.println(reversed);


    }
}
