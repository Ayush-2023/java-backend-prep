package dsa.week03;

/**
 * 19. Remove Nth Node From End of List
 * https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 * Time: O(N)  Space: O(1)
 */

public class P19RemoveNthNodeFromEndOfList {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head == null) {
            return head;
        }
        ListNode start = head;
        ListNode end = head;
        for(int i=0;i<n;i++){
            end = end.next;
        }
        if(end == null) {
            return head.next;
        }
        while(end.next != null) {
            end = end.next;
            start = start.next;
        }
        start.next = start.next.next;
        return head;
    }

    public ListNode removeNthFromEndV2(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode start = dummy, end = dummy;
        for (int i = 0; i <= n; i++) end = end.next;   // n+1 steps ahead
        while (end != null) { end = end.next; start = start.next; }
        start.next = start.next.next;
        return dummy.next;
    }

}
