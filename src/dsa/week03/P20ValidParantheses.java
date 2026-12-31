package dsa.week03;

import java.util.Deque;
import java.util.ArrayDeque;

/**
 * 20. Valid Parentheses
 * https://leetcode.com/problems/valid-parentheses/
 * Time: O(N)  Space: O(N)
 */

public class P20ValidParantheses {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for(int i=0;i<s.length();i++) {
            switch(s.charAt(i)) {
                case '{','[','(' -> stack.push(s.charAt(i));
                case '}' -> {
                    if(!stack.isEmpty() && stack.peek() == '{') {
                        stack.pop();
                    } else {
                        return false;
                    }
                }
                case ']' -> {
                    if(!stack.isEmpty() && stack.peek() == '[') {
                        stack.pop();
                    } else {
                        return false;
                    }
                }
                case ')' -> {
                    if(!stack.isEmpty() && stack.peek() == '(') {
                        stack.pop();
                    } else {
                        return false;
                    }
                }
            }
        }
        return stack.isEmpty();
    }
}
