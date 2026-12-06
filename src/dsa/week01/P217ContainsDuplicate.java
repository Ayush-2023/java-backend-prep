package dsa.week01;

import java.util.*;

/**
 * 217. Contains Duplicate
 * https://leetcode.com/problems/contains-duplicate/
 * Time: O(N)  Space: O(N)
 */

public class P217ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> elements = new HashSet<>();
        for(int num: nums) {
            if(!elements.add(num)) return true;
        }
        return false;
    }
}
