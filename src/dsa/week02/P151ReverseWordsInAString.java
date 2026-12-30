package dsa.week02;

import java.util.*;

/**
 * 151. Reverse Words in a String
 * https://leetcode.com/problems/reverse-words-in-a-string/
 * Time: O(N)  Space: O(N)
 */

public class P151ReverseWordsInAString {

    public String reverseWords(String s) {
        String ret = "";
        StringBuilder sb = new StringBuilder();
        List<StringBuilder> list = new ArrayList<>();
        for(int i=0;i<s.length();i++) {
            if(s.charAt(i) == ' ') {
                if(!sb.isEmpty()) {
                    list.add(sb);
                    sb = new StringBuilder();
                }
            } else {
                sb.append(s.charAt(i));
            }
            if(i==s.length()-1) {
                if(!sb.isEmpty()) {
                    list.add(sb);
                    sb = new StringBuilder();
                }
            }
        }


        for(int i=0;i<list.size();i++) {
            sb.append(list.get(list.size()-i-1));
            if(i!=list.size()-1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    public String reverseWordsV2(String s) {
        String[] w = s.trim().split("\\s+");
        Collections.reverse(Arrays.asList(w));
        return String.join(" ", w);
    }
}
