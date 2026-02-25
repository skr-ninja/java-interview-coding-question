package datastructure.array;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

    public static void main(String[] args) {

        int[] nums = {2, 7, 11, 15};
        int[] s = twoSum2(nums, 9);
        System.out.println(Arrays.toString(s));

    }

    public static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }

    public static int[] twoSum2(int[] nums, int target) {
        HashMap<Integer, Integer> twoMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (twoMap.containsKey(target-nums[i])){
               return new int[]{twoMap.get(target-nums[i]), i};
            }
            twoMap.put(nums[i], i);
        }
        return new int[]{};
    }
}
