package com.interview.array;

/**
 * This class demonstrates different ways to find:
 * 1. The largest and smallest number in an array
 * 2. The nth largest and nth smallest number in an array
 * 3. The largest and smallest number using Java 8 Streams
 *
 * Good for interview preparation (Array + Sorting + Streams).
 */
public class LargetAndSmallestNumber {

  /**
   * Finds the largest number in the array using iteration.
   *
   * Time Complexity: O(n) - single pass through array
   * Space Complexity: O(1) - constant extra space
   *
   * @param nums the input array
   * @return the largest number
   */
  public int largestNumber(int[] nums) {
    int largest = Integer.MIN_VALUE; // Initialize with smallest possible value
    for (int num : nums) {
      if (num > largest) {
        largest = num; // update if larger number found
      }
    }
    return largest;
  }

  /**
   * Finds the smallest number in the array using iteration.
   *
   * Time Complexity: O(n) - single pass through array
   * Space Complexity: O(1) - constant extra space
   *
   * @param nums the input array
   * @return the smallest number
   */
  public int smallestNumber(int[] nums) {
    int smallest = Integer.MAX_VALUE; // Initialize with largest possible value
    for (int num : nums) {
      if (num < smallest) {
        smallest = num; // update if smaller number found
      }
    }
    return smallest;
  }

  /**
   * Finds the nth largest number in the array.
   * Uses sorting in ascending order and picks element from the end.
   *
   * Time Complexity: O(n log n) - due to sorting
   * Space Complexity: O(1) (in-place sorting, but depends on sorting algo used internally)
   *
   * @param nums the input array
   * @param n    position from largest (e.g., n=2 means 2nd largest)
   * @return nth largest number
   */
  public int nthLargest(int[] nums, int n) {
    java.util.Arrays.sort(nums); // Sort in ascending order
    return nums[nums.length - n]; // Pick from end
  }

  /**
   * Finds the nth smallest number in the array.
   * Uses sorting in ascending order and picks element from the beginning.
   *
   * Time Complexity: O(n log n) - due to sorting
   * Space Complexity: O(1) (in-place sorting, but depends on sorting algo used internally)
   *
   * @param nums the input array
   * @param n    position from smallest (e.g., n=3 means 3rd smallest)
   * @return nth smallest number
   */
  public int nthSmallest(int[] nums, int n) {
    java.util.Arrays.sort(nums); // Sort in ascending order
    return nums[n - 1]; // Pick from beginning
  }

  /**
   * Finds the largest number in the array using Java 8 Streams.
   *
   * Time Complexity: O(n) - streams internally iterate through the array
   * Space Complexity: O(1) - no extra data structures used
   *
   * @param nums the input array
   * @return the largest number
   */
  public int findlargestStream(int[] nums) {
    return java.util.Arrays.stream(nums)
        .max()
        .orElse(Integer.MIN_VALUE); // handle empty array case
  }

  /**
   * Finds the smallest number in the array using Java 8 Streams.
   *
   * Time Complexity: O(n) - streams internally iterate through the array
   * Space Complexity: O(1) - no extra data structures used
   *
   * @param nums the input array
   * @return the smallest number
   */
  public int findSmallestStream(int[] nums) {
    return java.util.Arrays.stream(nums)
        .min()
        .orElse(Integer.MAX_VALUE); // handle empty array case
  }

  /**
   * Main method to test different approaches.
   */
  public static void main(String[] args) {
    LargetAndSmallestNumber obj = new LargetAndSmallestNumber();

    int[] arr = {3, 5, 7, 2, 8, -1, 4};

    // Iterative methods
    System.out.println("Largest Number: " + obj.largestNumber(arr));   // 8
    System.out.println("Smallest Number: " + obj.smallestNumber(arr)); // -1

    // Using sorting
    System.out.println("2nd Largest Number: " + obj.nthLargest(arr, 2));   // 7
    System.out.println("3rd Smallest Number: " + obj.nthSmallest(arr, 3)); // 3

    // Using Streams
    System.out.println("Largest using Stream: " + obj.findlargestStream(arr));   // 8
    System.out.println("Smallest using Stream: " + obj.findSmallestStream(arr)); // -1
  }
}
