package com.interview.string;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class LongestUniqueSubstring {

    public static void main(String[] args) {
        String s1 = "abcabcbb";

        findTheLongestSubstring(s1);

        System.out.println(lengthOfLognestSubtring(s1));

        String s2 = "pwwkew";
        System.out.println(lengthOfLognestSubtring2(s2)); // Expected: 3 ("wke")

        String s3 = "bbbbb";
        System.out.println(lengthOfLognestSubtring2(s3)); // Expected: 1 ("b")

    }

    private static int lengthOfLognestSubtring(String s1) {

        Set<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        for(int i=0; i<s1.length(); i++){
            while(set.contains(s1.charAt(i))){
                set.remove(s1.charAt(left++));
            }

            set.add(s1.charAt(i));
            maxLength = Math.max(maxLength, i - left + 1);
        }
        return maxLength;
    }

    private static int lengthOfLognestSubtring2(String s1) {
        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0;
        int maxLength = 0;
        for(int i=0; i<s1.length(); i++){
            char c = s1.charAt(i);
            if(map.containsKey(c)){
              left = Math.max(left, map.get(c) + 1);
            }

            map.put(c, i);
            maxLength = Math.max(maxLength, i - left + 1);
        }
        return maxLength;
    }


     private static void findTheLongestSubstring(String s){
        int left = 0;
        int maxLength = 0;
        int startIndex = 0;
        Set<Character> window = new HashSet<>();

        for(int right=0; right<s.length(); right++){
            char c = s.charAt(right);

            while(window.contains(c)){
                window.remove(c);
                left++;
            }

            window.add(c);

            int windowLength = right - left + 1;

            if (windowLength > maxLength) {

                maxLength = windowLength;
                startIndex = left;

            }


        }

         String longestSubstring = s.substring(startIndex, startIndex + maxLength);
         System.out.println("===longest========="+longestSubstring);
         System.out.println("========maxlength======"+maxLength);
     }

}
