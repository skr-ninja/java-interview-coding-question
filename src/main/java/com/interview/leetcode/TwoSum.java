package com.interview.leetcode;


import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TwoSum {


    public static void main(String[] args) {
        int [] arr = {2, 7, 11, 15};

        int [] arr1 = {3,2,4};

        int target = 9;

        //System.out.println(Arrays.toString(twoSumBruteForce(arr, target)));

        System.out.println(Arrays.toString(twoSumUsingHashMap(arr, target)));

        String s = "swiss";

        //Character ch=
          Map.Entry map1= s.chars()
                        .mapToObj(c -> (char)c)
                        .collect(Collectors.groupingBy(Function.identity()
                                , LinkedHashMap::new,Collectors.counting()))
                  .entrySet().stream().filter(e -> e.getValue() ==1).findFirst().orElse(null);

          System.out.println("===============:"+map1);


        String sentence = "EPAM is awesome";

     String result=   Arrays.stream(sentence.split(" "))
                //.map(String::trim)
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(), list -> {
                            Collections.reverse(list);

                            return String.join(" ", list);
                        }));

     System.out.println(result);

      String [] array = sentence.split(" ");
      System.out.println(Arrays.toString(array));

     Collections.reverse(Arrays.asList(array));


     System.out.println("========"+String.join(" ", array));

    }


    //  using brute force
     public static int[] twoSumBruteForce(int[] nums, int target) {

        //int[] result;

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                if (nums[i] + nums[j] == target) {

                  return new int[]{i, j};
                }
            }
        }

        return new int[]{0, 0};
     }


     public static int[] twoSumUsingHashMap(int[] nums, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (seen.containsKey(complement)) {
              return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }

        return new int[]{0, 0};
     }
}
