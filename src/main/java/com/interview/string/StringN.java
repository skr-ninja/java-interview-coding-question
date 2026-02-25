package com.interview.string;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class StringN {

    public static void main(String[] args) {
        // Get the Nth character of a string
        String str = "HelloWorld";
        int n = 3; // Example: Get the 3rd character
        if (n > 0 && n <= str.length()) {
            char nthChar = str.charAt(n - 1); // n-1 for zero-based index
            System.out.println("The " + n + "th character is: " + nthChar);
        } else {
            System.out.println("Invalid value of n");
        }

        // Reverse the string using StringBuilder
        StringBuilder s = new StringBuilder(str);
        s.reverse();
        System.out.println("Reversed string: " + s.toString());

        // Sort an array in descending order
        Integer[] arr = {2,3,6,8,9,10,13,2,5};
        Arrays.sort(arr, Collections.reverseOrder());
        System.out.println(Arrays.toString(arr)); // Print sorted array
        System.out.println(arr[arr.length - 1]); // Print minimum element (last one in descending)
        System.out.println(arr[0]); // Print maximum element (first one in descending)

        // Count the occurrence of each character in a string
        HashMap<String , Integer> countOccurance = new HashMap<>();
        for(String s1: str.split("")) {
            countOccurance.put(s1, countOccurance.getOrDefault(s1, 0) + 1);
        }
        System.out.println(countOccurance);

        // Reverse the string manually using a loop
        String reveersed = "";
        for(int i = str.length() - 1; i >= 0; i--) {
            reveersed += str.charAt(i);
        }
        System.out.println(reveersed);

        // Check if a string is a palindrome
        String palindrome = "madam";
        String stringBuilder = new StringBuilder(palindrome).reverse().toString();

        if(palindrome.equals(stringBuilder)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }

        // Generate Fibonacci series up to n1 terms
        int n1 = 10;
        int a = 0, b = 1;
        for(int i = 0; i < n1; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.print("\n");

        // Find maximum and minimum in an integer array
        int[] arrMaxMin = {3,5,7,2,8,-1,4};
        int max = arrMaxMin[0];
        int min = arrMaxMin[0];
        for(int i = 1; i < arrMaxMin.length; i++) {
            if(arrMaxMin[i] > max) {
                max = arrMaxMin[i];
            }
            if(arrMaxMin[i] < min) {
                min = arrMaxMin[i];
            }
        }
        System.out.println("Max Array : " + max);
        System.out.println("Min Array : " + min);

        // Check if two strings are anagrams
        String s1 = "listen";
        String s2 = "silent";

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if(Arrays.equals(arr1, arr2)) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }

        // Count and print duplicate characters in a string
        String string = "swiss";
        Map<Character, Integer> charCount = new LinkedHashMap<>();

        for(char c : string.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        for(Map.Entry<Character, Integer> entry : charCount.entrySet()) {
            if(entry.getValue() > 1) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }

        // Sort a map by values (ascending) and store in LinkedHashMap
        Map<String, Integer> map = new HashMap<>();
        map.put("apple", 5);
        map.put("banana", 2);
        map.put("cherry", 8);
        map.put("date", 3);

        LinkedHashMap<String, Integer> linkedHashMap = map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue()) // Sort by values
                .collect(
                        Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry::getValue,
                                (e1, e2) -> e1,
                                LinkedHashMap::new // Maintain insertion order
                        )
                );

        System.out.println(linkedHashMap); // Print sorted map
    }
}










