package com.test;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class Test7 {

    public static void main(String[] args) {

        int n1 = 121;
        int reverse = 0;
        int reminder;
        while(n1>0){
            reminder = n1%10;
            reverse = reverse*10+reminder;
            n1 =n1/10;
        }

        System.out.println("reverse : "+reverse);
        sumOfDigits(17);
    }


    public static void sumOfDigits(int n){
        int sum = 0;
        while(n>0){
           int reminder = n%10; // extract the last digit
            sum = sum+reminder; // add digit to sum
            n = n/10; // remove the last digit of number
        }

        System.out.println(sum);

        reverseGivenWord();
    }


    public static void reverseGivenWord() {
        String word= "Java is good programming langauges";

        String[] words = word.split(" ");
        System.out.println(word+" ");
        for(String str :words){
            String reversed = "";
            for(char c : str.toCharArray()){
                reversed = c+reversed;
            }
            System.out.print(reversed +" ");
        }


        String reversed=  Arrays.stream(word.split("\\s"))
                .map(s-> new StringBuilder(s).reverse().toString())
                        .collect(Collectors.joining(" "));
        System.out.println("\n================"+reversed);

        LCM();

        duplicateElementFromList();
    }


    public static void LCM(){
        int num1 = 12 ;
        int num2 = 18 ;

        int lcm = (num1*num2)/gcd(num1,num2);
        System.out.println(lcm);
    }

    public static int gcd(int a, int b){
        while(b!=0){
         int temp = b;
         b = a % b;
         a = temp;
        }
        return a;
    }


     public  static void duplicateElementFromList(){
        List<Integer> list = Arrays.asList(5,5,8,7,7);

         Set<Integer> duplicate = new HashSet<>();
         Set<Integer> seen = new HashSet<>();
         for(Integer i : list){
             if(!seen.add(i)){
                 duplicate.add(i);
             }

         }
         System.out.println(duplicate);


     }
}
