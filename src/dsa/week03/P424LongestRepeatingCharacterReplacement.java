package dsa.week03;

/**
 * 424. Longest Repeating Character Replacement
 * https://leetcode.com/problems/longest-repeating-character-replacement/
 * Time: O(N)  Space: O(1)
 */

public class P424LongestRepeatingCharacterReplacement {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int maxFreq=0, best=0;
        for(int start = 0, end = 0;end < s.length();end++) {
            maxFreq = Math.max(maxFreq, ++freq[s.charAt(end)-'A']);
            while((end-start+1) - maxFreq > k) {
                freq[s.charAt(start)-'A']--;
                start++;
            }
            best = Math.max(best, end-start+1);
        }
        return best;
    }


    public boolean isValid(String s, int k, int len) {
        int[] freq = new int[26];
        int maxFreq = 0;
        for(int i=0;i<s.length();i++) {
            freq[s.charAt(i)-'A']++;
            maxFreq = Math.max(maxFreq, freq[s.charAt(i) - 'A']);
            if(i >= len-1) {
                freq[s.charAt(i-len+1)-'A']--;
            }
        }
        return k+maxFreq>=len;
    }

    // Time: O(N Log(N))  Space: O(1)
    public int characterReplacementV2(String s, int k) {
        int start = 1;
        int end = s.length();
        while(start<end) {
            int mid = start + ((end - start)/2);
            if(isValid(s,k,mid)) {
                if(mid == end || !isValid(s,k,mid+1)) {
                    return mid;
                }
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return start;
    }
}
