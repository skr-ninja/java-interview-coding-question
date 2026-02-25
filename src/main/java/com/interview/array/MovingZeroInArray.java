package com.interview.array;

import java.util.Arrays;

public class MovingZeroInArray {


    public static void main(String[] args) {

        int [] smallestShift = {11, 14, 9, 15, 6, 8, 12, 2, 7};

        int [] arr = {1,4,0,5,0,0,1,0,0} ;

        int left=0,right=arr.length-1;

        // Moving zero left side (First Approach)
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                int temp = arr[left];
                arr[left] = arr[i];
                arr[i] = temp;
                left++;
            }
        }

        System.out.println("========First Approach=Left==============="+ Arrays.toString(arr));

        // Moving zero right side (First Approach)
        for (int i = arr.length-1; i >=0; i--) {
            if (arr[i] == 0) {
                int temp = arr[right];
                arr[right] = arr[i];
                arr[i] = temp;
                right--;

            }
        }

        System.out.println("========First Approach=Right==============="+ Arrays.toString(arr));


        // moving left second approach
        int index1 = arr.length-1;
        for (int i = arr.length-1; i >=0 ; i--) {
            if (arr[i] != 0) {
                arr[index1--] = arr[i];
            }
        }

         while (index1 >= 0) {
             arr[index1--] = 0;
         }

        System.out.println("========Second Approach=Left==============="+ Arrays.toString(arr));

        // Moving zero right (second Approach)
        int index=0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index++] = arr[i];
            }
        }


        while (index < arr.length) {
            arr[index++] = 0;
        }


        System.out.println("========Second Approach=Right==============="+ Arrays.toString(arr));


        shiftSmallestToLeft(smallestShift);
    }

    public static void shiftSmallestToLeft(int[] arr) {
        // Step 1: Find index of smallest element
        int minIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[minIndex]) {
                minIndex = i;
            }
        }

        // Step 2: Extract smallest element
        int minValue = arr[minIndex];

        // Step 3: Shift all elements between 0 and minIndex one step right
        for (int i = minIndex; i > 0; i--) {
            arr[i] = arr[i - 1];
        }

        // Step 4: Put smallest element at position 0
        arr[0] = minValue;

        System.out.println(Arrays.toString(arr));
    }

}
