package dsa.week03;

import java.util.Deque;
import java.util.ArrayDeque;
import java.util.List;
import java.util.ArrayList;

/**
 * 78. Subsets
 * https://leetcode.com/problems/subsets/
 * Time: O(N * 2^N)  Space: O(N * 2^N) [N space for Stack]
 */


public class P78Subsets {

    public void solve(int[] nums, int pos, Deque<Integer> cur, List<List<Integer>> sol) {
        if (pos == nums.length) {
            sol.add(new ArrayList<Integer>(cur));
        } else {
            solve(nums, pos + 1, cur, sol);
            cur.offerLast(nums[pos]);
            solve(nums, pos + 1, cur, sol);
            cur.pollLast();
        }
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> sol = new ArrayList<>();
        Deque<Integer> cur = new ArrayDeque<>();
        solve(nums, 0, cur, sol);
        return sol;
    }
}
