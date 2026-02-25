package com.interview.array;

import java.util.PriorityQueue;

public class KthSmallestAndLargestNumber {

    public static void main(String[] args) {

        int k = 3;
        int [] arr = {7,10,4,3,20,15};

        System.out.println("===kth smallest====="+kthSmallest(arr, k));

      //  System.out.println("===kth Largest====="+kthLargestNumber(arr, k));

    }

      public static int kthSmallest(int[] arr, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int element:arr){
            pq.add(element);
        }
        int result = 0;
        for(int i = 0;i<k;i++){
            result = pq.poll();
        }
        return result;
      }

}
