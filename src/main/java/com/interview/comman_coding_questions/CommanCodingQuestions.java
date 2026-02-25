package com.interview.comman_coding_questions;

import java.util.*;
import java.util.stream.Collectors;

public class CommanCodingQuestions {

    public static void main(String[] args) {

        String isPalindrome = "121";

        StringBuilder isPalindromeBuilder = new StringBuilder(isPalindrome).reverse();

        System.out.println("============"+isPalindrome);

        if(isPalindrome.equals(isPalindromeBuilder.toString())) {
            System.out.println("============"+isPalindrome);
        }

        String isPalindrome2 = "";
        for(char c : isPalindrome.toCharArray()) {
            isPalindrome2 += c;
        }

        if(isPalindrome2.equals(isPalindrome2)) {
            System.out.println("======method2======"+isPalindrome);
        }


        int[] arr = {1, 3, 5, 7, 9, 3, 3, 4, 5};

        Set<Integer> duplicates = new HashSet<>();
        for(int i : arr) {
            duplicates.add(i);
        }

        System.out.println("======duplicate======"+duplicates);


        int[] findMostFrequentlyArray = {1,2,2,3,3,3};

        Map<Integer,Integer> map = new HashMap<>();
        int maxCount = 0,result = 0;
        for(int i : findMostFrequentlyArray) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        for(Map.Entry<Integer,Integer> data : map.entrySet()) {
            if(data.getValue()>maxCount){
                maxCount = data.getValue();
                result = data.getKey();
            }
        }

        System.out.println("maxCount="+maxCount + " result="+result);


        int[] arr2 = {1,3,5,2,2};

        int totalSum = Arrays.stream(arr2).sum();

        int leftSum=0;

        for(int i : arr2) {
            int rightSum = totalSum - leftSum - i;

            if(leftSum==rightSum) {
                System.out.println("====eqblirimum==="+i);
            }
            leftSum+=i;
        }



        String sentence = "EPAM is sentence";

        String [] words = sentence.split(" ");

        Collections.reverse(Arrays.asList(words));

        System.out.println(String.join(" ", words));




    }

    public static  boolean isPalindrome(String str) {
        int left = 0 , right = str.length()-1;

        while(left < right) {
            if(str.charAt(left++) != str.charAt(right--)) return false;

        }

        return true;



    }


     int [] twoSum (int[] nums, int target) {

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i =0; i < nums.length; i++){
            if(map.containsKey(target-nums[i])){
              if(map.containsKey(target-nums[i]))  return new int[]{map.get(target-nums[i]), i};
                map.put(nums[i], i);
            }
        }

        return new int [] {};
     }
}
