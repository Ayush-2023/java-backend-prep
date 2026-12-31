package dsa.week03;

import java.util.*;

/**
 * 232. Implement Queue using Stacks
 * https://leetcode.com/problems/implement-queue-using-stacks/
 */

public class P232ImplementQueueUsingStack {

}

class MyQueue {

    private Deque<Integer> container;
    private Deque<Integer> temp;
    public MyQueue() {
        container = new ArrayDeque<>();
        temp = new ArrayDeque<>();
    }

    // Time: O(N)  Space: O(1)
    public void push(int x) {
        while(!container.isEmpty()) {
            temp.push(container.pop());
        }
        temp.push(x);
        while(!temp.isEmpty()){
            container.push(temp.pop());
        }
    }

    // Time: O(1)  Space: O(1)
    public int pop() {
        return container.pop();
    }

    // Time: O(1)  Space: O(1)
    public int peek() {
        return container.peek();
    }

    // Time: O(1)  Space: O(1)
    public boolean empty() {
        return container.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */

class MyQueueOptimized {

    private Deque<Integer> in;
    private Deque<Integer> out;
    public MyQueueOptimized() {
        in = new ArrayDeque<>();
        out = new ArrayDeque<>();
    }

    // Time: O(1)  Space: O(1)
    public void push(int x) {
        in.push(x);
    }

    // Time: O(N) and θ(1)  Space: O(1)
    public int pop() {
        peek(); return out.pop();
    }

    // Time: O(N) and θ(1)  Space: O(1)
    public int peek() {
        if(out.isEmpty()) {
            while (!in.isEmpty()) out.push(in.pop());
        }
        return out.peek();
    }

    // Time: O(1)  Space: O(1)
    public boolean empty() {
        return in.isEmpty() && out.isEmpty();
    }
}
