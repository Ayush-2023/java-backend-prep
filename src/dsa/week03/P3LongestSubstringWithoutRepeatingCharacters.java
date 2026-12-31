package dsa.week03;

/**
 * 3. Longest Substring Without Repeating Characters
 * https://leetcode.com/problems/longest-substring-without-repeating-characters/
 * Time: O(N)  Space: O(1)
 */


public class P3LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {
        int[] freq = new int[128];
        int sol = 0;
        for(int start = 0, end = 0; end < s.length();end++) {
            freq[s.charAt(end)]++;
            while(freq[s.charAt(end)] > 1) {
                freq[s.charAt(start)]--;
                start++;
            }
            sol = Math.max(sol, end - start + 1);
        }
        return sol;
    }
}
