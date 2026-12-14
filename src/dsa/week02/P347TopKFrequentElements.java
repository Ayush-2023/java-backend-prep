package dsa.week02;

import java.util.*;

/**
 * 347. Top K Frequent Elements
 * https://leetcode.com/problems/top-k-frequent-elements/
 * Time: O(N * log(N)  Space: O(N)
 */

public class P347TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.merge(num, 1, Integer::sum);
        }
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[0], b[0]));

        int count = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int[] temp = {entry.getValue(), entry.getKey()};
            minHeap.offer(temp);
            count++;
            if (count > k) {
                minHeap.poll();
                count--;
            }
        }


        int[] solution = new int[k];

        for (int i = 0; i < k; i++) {
            solution[i] = minHeap.poll()[1];
        }
        return solution;
    }
}
