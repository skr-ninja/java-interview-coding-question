package com.interview.leetcode.slidingwindow;

import java.util.HashSet;
import java.util.Set;

public class LongestSubString {

    public static void main(String[] args) {

        String s = "geeksforgeeks";
        System.out.println(longestSubString1(s));
    }


    public static int longestSubString(String s) {
        int left = 0;
        int maxLen = 0;

        Set<Character> set = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
          char ch = s.charAt(right);

          // if duplicate Found shrink from left
            while (set.contains(ch)) {
               set.remove(s.charAt(left));
               left++;
            }
            set.add(ch);

            maxLen = Math.max(maxLen, right - left + 1);

        }

        System.out.println(set);
        return maxLen;
    }


    public static String longestSubString1(String s) {
        int left = 0;
        int maxLen = 0;
        int startIndex = 0;

        Set<Character> set = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            while (set.contains(ch)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(ch);

            int currentLen = right - left + 1;

            if (currentLen > maxLen) {
                maxLen = currentLen;
                startIndex = left;  // mark starting index of the best window
            }
        }

        return s.substring(startIndex, startIndex + maxLen);
    }


    public static int longestSubstring(String s) {

        int res = 0;

        for (int i = 0; i < s.length(); i++) {

            boolean[] visited = new boolean[26];

            for (int j = i; j < s.length(); j++) {

                if (visited[s.charAt(j) - 'a'] == true) {

                    break;

                } else {
                    res = Math.max(res, j - i + 1);
                    visited[s.charAt(j) - 'a'] = true;

                }
            }
        }


        return res;
    }

   public static int longestSubstring2(String s) {
        int left = 0;
        int maxLen = 0;
        Set<Character> set = new HashSet<>();
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            while (set.contains(ch)) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(ch);
           maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
