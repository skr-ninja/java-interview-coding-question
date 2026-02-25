package com.interview.array;

import java.util.Arrays;

public class MedianTwoSortedArray {

    public  static  void main(String[] args) {
        int [] arr1 = {1,3};
        int [] arr2 = {2};
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int n = nums1.length;
        int m = nums2.length;

        int[] merged = new int[n + m];

        System.arraycopy(nums1, 0, merged, 0, n);
        System.arraycopy(nums2, 0, merged, n, m);
        Arrays.sort(merged);

        int total = n+m;

        if (total % 2 == 0) {
            return merged[total / 2];
        }
        return 0.0;
    }
}
