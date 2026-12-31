package dsa.week03;

/**
 * 35. Search Insert Position
 * https://leetcode.com/problems/search-insert-position/
 * Time: O(Log(N))  Space: O(1)
 */

public class P35SearchInsertPosition {
    public int searchInsert(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;
        while(start <= end) {
            int mid;
            mid = start + ((end-start)/2);
            if(nums[mid] == target) {
                return mid;
            } else if(nums[mid] < target) {
                start = mid + 1;
            } else if (start == mid || nums[mid-1] < target) {
                return mid;
            } else {
                end = mid - 1;
            }
        }
        return nums.length;
    }

    public int searchInsertV2(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) start = mid + 1;
            else end = mid - 1;
        }
        return start;
    }
}
