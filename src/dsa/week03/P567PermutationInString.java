package dsa.week03;

/**
 * 567. Permutation in String
 * https://leetcode.com/problems/permutation-in-string/
 * Time: O(N)  Space: O(1)
 */

public class P567PermutationInString {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) {
            return false;
        }
        int[] freq = new int[26];

        for(int i=0;i<s1.length();i++) {
            freq[s1.charAt(i)-'a']++;
        }
        for(int i=0;i<s2.length();i++) {
            freq[s2.charAt(i)-'a']--;
            if(i>=s1.length()-1) {
                boolean allZero = true;
                for(int j=0;j<26;j++){
                    if(freq[j]!=0){
                        allZero = false;
                        break;
                    }
                }
                if(allZero) {
                    return true;
                }
                freq[s2.charAt(i-s1.length()+1)-'a']++;
            }
        }
        return false;
    }
}
