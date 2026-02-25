package com.interview.array;

import java.util.*;

public class MostRepetedNumber {


    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 3, 2, 3, 4, 1, 3, 2, 1, 1);

        // Count frequency
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (Integer num : numbers) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Find most repeated
        int mostRepeated = numbers.get(0);
        int maxCount = 0;
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                mostRepeated = entry.getKey();
                maxCount = entry.getValue();
            }
        }

        System.out.println("Most Repeated Element: " + mostRepeated + ". Max Count: " + maxCount);


        String string = "swiss";

        Map<Character, Integer> charCount = new LinkedHashMap<>();

        for(char c : string.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);

        }
         for(Map.Entry<Character, Integer> entry : charCount.entrySet()) {
             if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " " + entry.getValue());
             }
         }

        // select count(1) from users where username= 'newuser';
    }
}
