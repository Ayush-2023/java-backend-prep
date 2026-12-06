package dsa.week01;

/**
 * 26. Remove Duplicates from Sorted Array
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 * Time: O(N)  Space: O(1)
 */

public class P26RemoveDuplicatesFromSortedArray {
    public int removeDuplicates(int[] nums) {
        int cur = 0;
        for (int i = 0; i < nums.length; i++) {
            if ((i == 0) || (nums[i] != nums[i - 1])) {
                nums[cur++] = nums[i];
            }
        }
        return cur;
    }
}
