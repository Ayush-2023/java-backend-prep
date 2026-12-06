package dsa.week01;

import java.util.*;

/**
 * 1. Two Sum
 * https://leetcode.com/problems/two-sum/
 * Time: O(N)  Space: O(N)
 */

public class P1TwoSum  {
    public int[] twoSum(int[] nums, int target) throws IllegalArgumentException {
        int[] solution = new int[2];
        Map<Integer, Integer> positions = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer targetPosition = positions.get(target - nums[i]);
            if(targetPosition == null) {
                positions.put(nums[i], i);
            } else {
                return new int[]{targetPosition, i};
            }
        }
        throw new IllegalArgumentException("no solution");
    }
}
