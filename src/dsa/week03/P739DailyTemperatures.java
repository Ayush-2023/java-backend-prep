package dsa.week03;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 739. Daily Temperatures
 * https://leetcode.com/problems/daily-temperatures/
 * Time: O(N)  Space: O(N)
 */

public class P739DailyTemperatures {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] sol = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=temperatures.length - 1; i>=0;i--) {
            while((!stack.isEmpty()) && (temperatures[stack.peek()] <= temperatures[i])) {
                stack.pop();
            }
            if(stack.isEmpty()) {
                sol[i] = 0;
            } else {
                sol[i] = stack.peek() - i;
            }
            stack.push(i);
        }
        return sol;
    }
}
