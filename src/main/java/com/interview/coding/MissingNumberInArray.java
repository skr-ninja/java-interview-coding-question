package com.interview.coding;

public class MissingNumberInArray {

    public static void main(String[] args) {

        int[] array = {1, 3, 2, 0, 5};

        System.out.println("===missing=number========" + missingNumber(array));
    }

    public static int missingNumber(int[] nums) {
        int n = nums.length;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int num : nums) {
            actualSum += num;
        }
        return expectedSum - actualSum;
    }
}
