package dsa.week02;

import java.util.*;

/**
 * 49. Group Anagrams
 * https://leetcode.com/problems/group-anagrams/
 * Time: O(N * M)  Space: O(N * M) where N = number of strings and M is length of largest string
 */

public class P49GroupAnagrams {
        public List<List<String>> groupAnagrams(String[] strs) {
            Map<String, List<String>> map = new HashMap<>();
            for(String str: strs) {
                int[] freq = new int[26];
                for(int i=0;i<str.length();i++){
                    freq[str.charAt(i)-'a']++;
                }
                StringBuilder temp = new StringBuilder();
                for(int i=0;i<26;i++) {
                    for(int j=0;j<freq[i];j++){
                        temp.append(i+'a');
                    }
                }
                String key = temp.toString();
                List<String> list = map.get(key);
                if(list != null) {
                    list.add(str);
                } else {
                    List<String> newList = new ArrayList<String>();
                    newList.add(str);

                    map.put(key, newList);
                }
            }
            List<List<String>> solution = new ArrayList<List<String>>();
            for(String key: map.keySet()) {

                solution.add(map.get(key));
            }
            return solution;
        }
}
