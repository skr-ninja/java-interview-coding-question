package com.interview.oops;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class TestFinalClass {
    private final Date date;


    public TestFinalClass(Date date) {
        if (date == null) {
            throw new NullPointerException("date can not be null");
        }
        this.date = new Date(date.getTime());
    }

    public Date getBirthdayDate() {
        return new Date(date.getTime());
    }

    public static void main(String
                            [] args) {

        Date birthday = new Date();
        TestFinalClass testFinalClass = new TestFinalClass(birthday);
        testFinalClass.getBirthdayDate().setTime(0);



       String palindrome= "kayak";

       StringBuilder stringBuilder = new StringBuilder(palindrome).reverse();

       if (stringBuilder.toString().equals(palindrome)) {
           System.out.println("Palindrome");
       }

       System.out.println(isPalindrome(palindrome));

       int [] arr = {1,2,3,4,5,6,2,3,9};
        HashSet<Integer> seen = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            if (!seen.add(arr[i])) {
               System.out.println(arr[i]);
            }

        }

        System.out.println(seen);

        int [] arr1 = {1,2,2,3,3,3};

        Map.Entry<Integer,Long> map = Arrays.stream(arr1).boxed().toList().stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);
        System.out.println(map);


        int[] arr2 = {1,3,5,2,2};

        int total =  Arrays.stream(arr2).sum();
        int leftSum = 0;

        for (int i = 0; i < arr2.length; i++) {

            if(leftSum==total-leftSum-arr2[i]){
                System.out.println("Equilibrium index: "+arr2[i]);

            };
            leftSum +=arr2[i];
        }

    }

    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left++) != str.charAt(right--)) {
                return false;
            }

        }

        return true;
    }

}
