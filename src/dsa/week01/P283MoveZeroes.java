package dsa.week01;

/**
 * 283. Move Zeroes
 * https://leetcode.com/problems/move-zeroes/
 * Time: O(N)  Space: O(1)
 */

public class P283MoveZeroes {
    public void moveZeroes(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] != 0) {
                nums[count++] = nums[i];
            }
        }
        for (int i = count; i < nums.length; i++) {
            nums[i] = 0;
        }
    }

    public void moveZeroesV2(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if ((i != count) && nums[i] != 0) {
                int temp = nums[count];
                nums[count] = nums[i];
                nums[i] = temp;
                count++;
            }
        }
    }
}
