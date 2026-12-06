package dsa.week01;

import java.util.*;

/**
 * 1480. Running Sum of 1d Array
 * https://leetcode.com/problems/running-sum-of-1d-array/
 * Time: O(N)  Space: O(N)
 */

public class P1480RunningSum {
    public int[] runningSum(int[] nums) {
        int[] sol = new int[nums.length];
        int runningSum = 0;
        for (int i = 0; i < nums.length; i++) {
            runningSum += nums[i];
            sol[i] = runningSum;
        }

        return sol;
    }
}
