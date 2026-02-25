package com.test;

public class TestMan1 {

    public static void main(String[] args) {

//        Given a string s, return the longest
//                palindromic
//        substring
//        in s.
//
//        Example 1:
//        Input: s = "babad"
//        Output: "bab"
//        Explanation: "aba" is also a valid answer.
//                Example 2:



        String  s =  "babad";

        String s1  = s.substring(0,3);
        System.out.println(s1);



        StringBuilder s2 = new StringBuilder(s1).reverse();
        System.out.println(s2);

        if(s1.equals(s2.toString())){
            System.out.println("Palindrom String");
        }


        System.out.println("input : "+s);
        String longestSubString = s.substring(0, 1);

        for (int i = 0; i < s.length(); i++) {

            for (int j = i + 1; j <=s.length(); j++) {

                String sub = s.substring(i, j);
                System.out.println("======="+sub);

                if (isPalindrome(sub) && sub.length() > longestSubString.length()) {
                    longestSubString = sub;
                    System.out.println("Longest sub string : "+longestSubString);
                }
            }
        }

        System.out.println("longest:  "+ longestSubString);


        System.out.println("number is Prime : "+ isPrime(101));



        try{

        }catch (Exception e){
            e.printStackTrace();
        }
    }


    public static boolean isPalindrome(String sub) {
        StringBuilder sb = new StringBuilder(sub).reverse();
        if (sb.toString().equals(sub)) {
            return true;
        }
        return false;
    }


     public static boolean isPrime(int num) {
        int numberOfIteration=0;
         if (num <= 1) return false; // 0, 1 are not primes
         for (int i = 2; i < Math.sqrt(num); i++) {
            System.out.println("i : "+i);
            numberOfIteration = i;

            if (num % i == 0) {
                return false;
            }
        }

         System.out.println("i== : "+numberOfIteration);
        return true;
     }
}
