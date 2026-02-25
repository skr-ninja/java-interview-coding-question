package com.test;

import java.util.*;

public class Test5 {

    // Given a sentence, find the longest word that has only unique characters using Java 8 streams.


    public static void main(String[] args) {

//        String input = "Developers love coding challenges";
//
//        char[] arr = input.toCharArray();
//
//        HashMap<Character, Integer> hashMap = new HashMap<>();
//
//        for (char c : arr) {
//            hashMap.put(c, hashMap.getOrDefault(c, 0) + 1);
//        }
//
//        int max = 0;
//
//        for (Map.Entry<Character, Integer> entry : hashMap.entrySet()) {
//            if (entry.getValue() > max) {
//                max = entry.getValue();
//            }
//            //   System.out.println(entry.getKey() + " " + entry.getValue());
//
//        }






         /* Given a list of words, group them by anagrams, and sort the groups by the frequency (descending) of words in each group.
    Within each group, sort the words in ascending order.

    Input example:
    List<String> input = Arrays.asList(
            "listen", "silent", "enlist", "google", "gooegl", "inlets", "cat", "act", "tac", "dog"
    );

    Expected output:
            [
            [enlist, inlets, listen, silent],    // 4 words
            [act, cat, tac],                     // 3 words
            [google, gooegl],                   // 2 words
            [dog]                                // 1 word
            ]*/


//        List<String> input1 = Arrays.asList("listen", "silent", "enlist", "google", "gooegl", "inlets", "cat", "act", "tac", "dog");
//
//        HashMap<String, List<String>> map = new HashMap<>();
//
//        for (int i = 0; i < input1.size(); i++) {
//            String s = input1.get(i);
//            String s1 = input1.get(i + 1);
//            char[] c = s.toCharArray();
//            char[] c1 = s1.toCharArray();
//            Arrays.sort(c);
//            Arrays.sort(c1);
//            Arrays.equals(c, c1);
//
//        }


        String input2 = "Developers love coding challenges";

        String result = Arrays.stream(input2.split("\\s+"))
                // filter words that have all unique characters
                .filter(word -> word.length() == word.chars().distinct().count())
                // find the longest one
                .max(Comparator.comparingInt(String::length)).orElse("");

        System.out.println("Longest word with unique characters: " + result);


        int maxCount =0;
        String maxWord = "";
        String [] words = input2.split("\\s+");
        for (String word : words) {
            maxCount = Math.max(maxCount, word.length());
            long distinctCount = word.chars().distinct().count() ;
            if (word.length() == distinctCount && word.length() > maxWord.length()) {
                    maxCount = word.length();
                    maxWord = word;

            }

        }


        System.out.println("========maxWord=first=Approach======="+maxWord);


        int maxCount1 =0;
        String maxWord1 = "";
        String [] words1 = input2.split("\\s+");
        for (String word : words1) {
            if (getUniqueCharactersInStr(word) && word.length() > maxWord1.length()) {
                maxCount1 = word.length();
                maxWord1 = word;

            }

        }

        System.out.println("========max=Word=second=approach======"+maxWord1);

        getAnagramBehalfFrequency();

    }

    public static boolean getUniqueCharactersInStr(String input) {
        for (int i = 0; i < input.length(); i++) {
            for (int j = i + 1; j < input.length(); j++) {
                if (input.charAt(i) == input.charAt(j)) {
                    System.out.println("Duplicate Found : " + input.charAt(i) + " " + input.charAt(j));
                    return false;
                }
            }
        }
        return true;
    }


    public static void getAnagramBehalfFrequency() {

       // Given a list of words, group them by anagrams, and sort the groups by the frequency (descending) of words in each group.
       // Within each group, sort the words in ascending order.

        HashMap<String, List<String>> map = new HashMap<>();

        List<String> input = Arrays.asList("listen", "silent", "enlist", "google", "gooegl", "inlets", "cat", "act", "tac", "dog");

           for (String word : input) {

               char[] chars =word.toCharArray();
               Arrays.sort(chars);
               String key = new String(chars);
               System.out.println("=====key========"+key);

               if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
               }
                 map.get(key).add(word);
           }

           System.out.println("======anagramMap============"+map);

           ArrayList<List<String>> list = new ArrayList<>(map.values());

           for(List<String> list1 : list) {
               Collections.sort(list1);
           }
           System.out.println("======list============"+list);

           Collections.sort(list,new Comparator<List<String>>() {

               @Override
               public int compare(List<String> o1, List<String> o2) {
                   return Integer.compare(o2.size(), o1.size());
               }
           });

           for(List<String> list2 : list) {
               System.out.println("======anagroup=list============"+list2);
           }


          // list.stream().sorted().forEach(System.out::println);

           //ArrayList<List<String>> list2 = list.stream().sorted(Comparator.comparing(strings -> strings.f)).toList();
    }

     public static boolean isCheckAnagram(String word1, String word2) {
        if (word1.length() != word2.length()) {
            return false;
        }
        char[] chars1 = word1.toCharArray();
        char[] chars2 = word2.toCharArray();
        Arrays.sort(chars1);
        Arrays.sort(chars2);
        return Arrays.equals(chars1, chars2);
     }


}
