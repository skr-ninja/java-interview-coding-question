package com.interview.array;

public class RotateSortedArray {
    public static void main(String[] args) {
        int [] arr ={4,5,6,7,0,1,2};

        RotateSortedArray rotateSortedArray = new RotateSortedArray();


        System.out.println("Index of :"+rotateSortedArray.search(arr,1));
    }


    public int search(int[] nums, int target) {

        if (nums == null || nums.length == 0) {
            return -1;
        }

        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if(nums[mid] == target) {
                return mid;
            }

            // Check is left half is sorted
            if (nums[left] <= nums[mid]) {

                if (nums[left] > target && nums[mid] < target) {
                         right = mid - 1;
                }
                else {
                    left = mid + 1;
                }
            }
            // Right half is sorted
            else {
                 if (nums[mid] > target && target <= nums[right]) {
                     left = mid + 1;
                 }
                 else {
                     right = mid - 1;
                 }
            }
        }
        return -1;
    }
}
