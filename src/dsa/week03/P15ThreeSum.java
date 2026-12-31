package dsa.week03;

import java.util.*;

/**
 * 15. 3Sum
 * https://leetcode.com/problems/3sum/description/
 * Time: O(N^2)  Space: O(1)
 */


public class P15ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> sol = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++) {
            if(nums[i]>0) break;
            if(i>0 && nums[i] == nums[i-1]) continue;
            for(int start = i+1, end = nums.length - 1;start < end;) {
                if(nums[start] + nums[end] + nums[i] == 0) {
                    sol.add(List.of(nums[i], nums[start], nums[end]));
                    do {
                        start ++;
                    } while( start < end && nums[start] == nums[start - 1]);
                    do {
                        end --;
                    } while( start < end && nums[end] == nums[end + 1]);
                } else if(nums[start] + nums[end] + nums[i] < 0) {
                    do {
                        start ++;
                    } while( start < end && nums[start] == nums[start - 1]);
                } else {
                    do {
                        end --;
                    } while( start < end && nums[end] == nums[end + 1]);
                }
            }
        }
        return sol;
    }

    // Time: O(N^2 Log(N))  Space: O(1)
    public List<List<Integer>> threeSumV2(int[] nums) {
        List<List<Integer>> sol = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++) {
            if(i>0 && nums[i] == nums[i-1]) continue;
            for(int j=i+1;j<nums.length;j++) {
                if(j>i+1 && nums[j] == nums[j-1]) continue;
                int start = j+1;
                int end = nums.length - 1;
                while(start <= end) {
                    int mid = start + ((end - start)/2);
                    if(nums[mid] + nums[i] + nums[j] == 0) {
                        sol.add(List.of(nums[i],nums[j],nums[mid]));
                        break;
                    } else if(nums[mid] + nums[i] + nums[j] < 0) {
                        start = mid + 1;
                    } else {
                        end = mid - 1;
                    }
                }
            }
        }
        return sol;
    }
}
