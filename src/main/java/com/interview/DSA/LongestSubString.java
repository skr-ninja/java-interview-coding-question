package com.interview.DSA;

import java.util.HashMap;
import java.util.HashSet;

public class LongestSubString {

    public static void main(String []args){


        String s1 = "sussnilerttwe";
        HashMap<Character,Integer> map = new HashMap<>();

        for(int i = 0 ;i<s1.length();i++){
            map.put(s1.charAt(i),map.getOrDefault(s1.charAt(i),0)+1);
        }

        System.out.println(map);

        map.forEach((k,v)->{
            System.out.println("Key :"+k + " Value :"+v);
        });

        String input = "abcabcbb";

        System.out.println("=====input======="+longestSubString(input));


        System.out.println(maxLoss(new int[]{7, 1, 5, 3, 6, 4}));  // 6 (bought at 7, sold at 1)
        System.out.println(maxLoss(new int[]{10, 8, 3, 9, 2}));     // 8 (10 → 2)
        System.out.println(maxLoss(new int[]{1, 2, 3, 4, 5}));      // 0
        System.out.println(maxLoss(new int[]{5, 4, 3, 2, 1}));      // 4 (5 → 1)
        System.out.println(maxLoss(new int[]{1}));                  // 0

    }

    public static int longestSubString(String s) {
         int left = 0; int max = 0;
         HashSet<Character> hashSet = new HashSet<>();

         for (int right = 0; right < s.length(); right++) {
          // if character already exist move to left pointer
             while (hashSet.contains(s.charAt(right))) {
              hashSet.remove(s.charAt(right));
              left++;
             }
             hashSet.add(s.charAt(right));

             max = Math.max(max, right - left+1);
         }

        return max;
    }


    public static int maxLoss(int [] price) {

        int minPriceSoFar = price[0];
        int maxLoss=0;

        for (int i = 1; i < price.length; i++) {
            int currentPrice = price[i];

            int potentialLoss = currentPrice-minPriceSoFar;
            maxLoss = Math.max(maxLoss,potentialLoss);

            minPriceSoFar = Math.min(minPriceSoFar,currentPrice);
        }
        return maxLoss;
    }
}
