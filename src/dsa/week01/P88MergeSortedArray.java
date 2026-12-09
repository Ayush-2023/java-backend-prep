package dsa.week01;

/**
 * 88. Merge Sorted Array
 * https://leetcode.com/problems/merge-sorted-array/
 * Time: O(N+M)  Space: O(1)
 */

public class P88MergeSortedArray {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        for(int i=0, j=0, k=0;i<n+m;i++){
            if(k == n) {
                nums1[n+m-i-1] = nums1[m-j-1];
                j++;
            } else if(j == m) {
                nums1[n+m-i-1] = nums2[n-k-1];
                k++;
            } else {
                if(nums1[m-j-1] >= nums2[n-k-1]) {
                    nums1[n+m-i-1] = nums1[m-j-1];
                    j++;
                } else {
                    nums1[n+m-i-1] = nums2[n-k-1];
                    k++;
                }
            }
        }
    }
}
