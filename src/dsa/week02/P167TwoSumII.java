package dsa.week02;

/**
 * 167. Two Sum II - Input Array Is Sorted
 * https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
 * Time: O(N)  Space: O(1)
 */

public class P167TwoSumII {
    public int[] twoSum(int[] numbers, int target) {
        int low = 0;
        int high = numbers.length - 1;
        int[] sol = new int[2];
        while (low < high) {
            int sum = numbers[low] + numbers[high];
            if (sum == target) {
                sol[0] = low + 1;
                sol[1] = high + 1;
                return sol;
            } else if (sum > target) {
                high--;
            } else {
                low++;
            }
        }
        return sol;
    }

    // Time: O(N)  Space: O(4040)
    public int[] twoSumV2(int[] numbers, int target) {
        int[] hash = new int[4040];
        int offset = 2020;
        int[] sol = new int[2];
        for (int i = 0; i < numbers.length; i++) {
            if (hash[target - numbers[i] + offset] == 0) {
                hash[numbers[i] + offset] = i + 1;
            } else {
                sol[0] = hash[target - numbers[i] + offset];
                sol[1] = i + 1;
                return sol;
            }
        }
        return sol;
    }

    // Time: O(N)  Space: O(N * Log(N))
    public int[] twoSumV3(int[] numbers, int target) {
        int[] sol = new int[2];
        for (int i = 0; i < numbers.length; i++) {
            int start = i + 1;
            int end = numbers.length - 1;
            while (start <= end) {
                int mid = start + ((end - start) / 2);
                if (numbers[mid] == target - numbers[i]) {
                    sol[0] = i + 1;
                    sol[1] = mid + 1;
                    return sol;
                } else if (numbers[mid] > target - numbers[i]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return sol;
    }
}
