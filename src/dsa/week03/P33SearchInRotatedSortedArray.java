package dsa.week03;


/**
 * 33. Search in Rotated Sorted Array
 * https://leetcode.com/problems/search-in-rotated-sorted-array/description/
 * Time: O(Log(N))  Space: O(1)
 */

public class P33SearchInRotatedSortedArray {
    public int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;
        while(start <= end) {
            int mid = start + ((end-start)/2);
            if(nums[mid] == target) {
                return mid;
            } else if(nums[start] <= nums[end]) {
                // simple BS
                if(nums[mid] < target) start = mid + 1;
                else end = mid - 1;
            } else {
                if(nums[start] <= nums[mid]) {
                    // First Half is simple BS
                    if(nums[start] <= target && target < nums[mid]) end = mid - 1;
                    else start = mid + 1;
                } else {
                    // Second Half is simple BS
                    if(nums[mid] < target && target <= nums[end]) start = mid + 1;
                    else end = mid - 1;
                }
            }
        }
        return -1;
    }

    public int searchV2(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;
        while(start <= end) {
            int mid = start + ((end-start)/2);
            if(nums[mid] == target) {
                return mid;
            } else {
                if(nums[start] <= nums[mid]) {
                    // First Half is simple BS
                    if(nums[start] <= target && target < nums[mid]) end = mid - 1;
                    else start = mid + 1;
                } else {
                    // Second Half is simple BS
                    if(nums[mid] < target && target <= nums[end]) start = mid + 1;
                    else end = mid - 1;
                }
            }
        }
        return -1;
    }
}
