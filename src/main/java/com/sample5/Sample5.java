package com.sample5;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Sample5 {

   public static void main(String[] args) {
       List<Integer> list = Arrays.asList(50,80,90,4,10,20,21,8,9,10);

       int highestNumber = list.stream().max(Integer::compareTo).get();
       System.out.println(highestNumber);

       Collections.sort(list);

       //System.out.println(list);

       System.out.println(list.get(list.size()-1));


       int max = Integer.MIN_VALUE;

       for (int i = 0; i < list.size(); i++) {
           if (list.get(i) > max) {
               max = list.get(i);
           }
       }

       System.out.println("====Using loop===="+max);

       int a=10;
       int b=20;
       swap1(a,b);
   }


    public void swap(int a, int b) {
       // a =10 , b=20
       // output b=10, a=20
       a = a + b;  // 10+20=30
       b = a - b; // 30-20 =10
       a= a -b;  // 30-10 =20
    }

    public static void swap1(int a , int b) {
        // a =10 , b=20
        // output b=10, a=20
         int temp = a;
          a = b;
          b = temp;


         System.out.println(a);
         System.out.println(b);
    }
}
