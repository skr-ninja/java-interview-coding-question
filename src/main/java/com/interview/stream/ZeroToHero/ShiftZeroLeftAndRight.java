package com.interview.stream.ZeroToHero;

import java.util.Arrays;

public class ShiftZeroLeftAndRight {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 0, 0, 6, 0, 8, 0, 7, 8};

       //  shiftZeroLeft(arr);
        shiftZeroRight2(arr);
        leftShift2(arr);
    }

    public static void shiftZeroLeft(int[] arr) {
        int pos = arr.length - 1;

        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] != 0) {
                arr[pos--] = arr[i];
            }
        }

       // System.out.println(Arrays.toString(arr));

        while (pos >= 0) {
            arr[pos--] = 0;
        }

        System.out.println(Arrays.toString(arr));




    }

    public static void shiftZeroRight(int[] arr) {
        int pos = 0 ;
        for (int num : arr) {
            if (num != 0) {
             arr[pos++] = num;
            }
        }

        while (pos < arr.length) {
            arr[pos++] = 0;
        }

        System.out.println(Arrays.toString(arr));



    }


    public  static void shiftZeroRight2(int[] arr) {

         int pos = 0 ;
         for (int i =0 ; i < arr.length ; i++) {
             if (arr[i] != 0) {
                 int temp = arr[i];
                 arr[i] = arr[pos];
                 arr[pos] = temp;
                 pos++;
             }
         }

         System.out.println(Arrays.toString(arr));
    }

    public static void leftShift2(int[] arr) {

        int pos =arr.length - 1;

        for( int i = arr.length -1 ; i>=0; i--){
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i]=arr[pos];
                arr[pos]=temp;
                pos--;
            }
        }

        System.out.println(Arrays.toString(arr));


    }


}
