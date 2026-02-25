package com.interview.stream;

import java.util.Arrays;
import java.util.Collections;

public class ReversArrayStream {

    public static void main(String[] args) {

        int [] arr = {1,2,3,4,5};


        System.out.println(" Original Array :"+Arrays.toString(arr));
        reverse(arr);
        System.out.println("reverse :"+Arrays.toString(arr));


        int [] arr1 = {1,2,3,4,5};

        int [] reversed = new int[arr1.length];

        Arrays.setAll(reversed , i->arr1[arr1.length-i-1]);

        System.out.println(" Original Array :"+Arrays.toString(arr1));
        System.out.println(" reverse :"+Arrays.toString(reversed));

    }


     // using in-place of approach
    public static void reverse(int[] arr) {

        if(arr==null || arr.length==0) return;

        int left = 0;
        int right = arr.length-1;

         while(left<right) {
             int temp = arr[left];
             arr[left] = arr[right];
             arr[right] = temp;
             left++;
             right--;

         }

    }
}
