package com.interview.string;

public class MinDistanceBetweenWords {

    public static void main(String[] args) {

        String s= "the quick brown fox jumps over the lazy dog";

        String word1 = "quick";

        String word2 = "dog";

        minDistanceBetweenWords(s,word1,word2);
    }

    private static void minDistanceBetweenWords(String s, String word1, String word2) {

        String [] words = s.split(" ");

        int index1 =-1;
        int index2 =-1;
        int minDistance = Integer.MAX_VALUE;

        for (int i = 0; i < words.length; i++) {
            if(words[i].equals(word1)) {
                index1 = i;
            }
            if(words[i].equals(word2)) {
                index2 = i;
            }

            if(index1 != -1 && index2 != -1) {
                int distance = Math.abs(index1 - index2);
                System.out.println(distance);
                minDistance = Math.min(minDistance,distance);
            }
        }


        System.out.println(minDistance);
    }
}
