package dsa.week03;

import java.util.Deque;
import java.util.ArrayDeque;

/**
 * 155. Min Stack
 * https://leetcode.com/problems/min-stack/
 * Time: O(N)  Space: O(N) where N = number of operations
 */

public class P155MinStack {
    class MinStack {
        private Deque<Integer> stack;
        private Deque<Integer> minElement;
        public MinStack() {
            stack = new ArrayDeque<>();
            minElement = new ArrayDeque<>();
        }

        //  Time: O(1)  Space: O(1)
        public void push(int value) {
            stack.push(value);
            if(minElement.isEmpty()) {
                minElement.push(value);
            } else {
                minElement.push( Math.min(minElement.peek(), value));
            }
        }

        //  Time: O(1)  Space: O(1)
        public void pop() {
            stack.pop();
            minElement.pop();
        }

        //  Time: O(1)  Space: O(1)
        public int top() {
            return stack.peek();
        }

        //  Time: O(1)  Space: O(1)
        public int getMin() {
            return minElement.peek();
        }
    }

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
}
