package dsa.week03;

/**
 * 141. Linked List Cycle
 * https://leetcode.com/problems/linked-list-cycle/
 * Time: O(N)  Space: O(1)
 */

public class P141LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public boolean hasCycleV2(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while(true) {
            if(slow == null || fast == null) {
                return false;
            }
            slow = slow.next;
            if(fast.next == null) {
                return false;
            }
            fast = fast.next.next;

            if(fast == slow) {
                return true;
            }
        }
    }
}
