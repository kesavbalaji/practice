package com.study.project.learning;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Testing8 {


    public static int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        throw new IllegalArgumentException("No solution found");
    }

    public static void main(String[] args) {

        int[] nums = {3,2,4};
        int target = 6;

        int[] result = twoSum(nums, target);

        System.out.println("Indices: " + Arrays.toString(result));
        System.out.println("Values: " + nums[result[0]] + " + " + nums[result[1]]);
    }

}
