package dsa.week01;

/**
 * 242. Valid Anagram
 * https://leetcode.com/problems/valid-anagram/
 * Time: O(N)  Space: O(1)
 */

public class P242ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < t.length(); i++) {
            freq[t.charAt(i) - 'a']--;
        }
        for (int i : freq) {
            if (i != 0) return false;
        }
        return true;
    }
}
