package dsa.week03;

/**
 * 11. Container With Most Water
 * https://leetcode.com/problems/container-with-most-water/
 * Time: O(N)  Space: O(1)
 */


public class P11ContainerWithMostWater {
    public int maxArea(int[] height) {
        int sol = 0;
        for(int start = 0, end = height.length -1;start < end;) {
            sol = Math.max(sol, Math.min(height[start], height[end]) * (end-start));
            if(height[start] < height[end]) {
                start ++;
            } else {
                end --;
            }
        }
        return sol;
    }
}
