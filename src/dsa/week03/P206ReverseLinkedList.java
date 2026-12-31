package dsa.week03;

/**
 * 206. Reverse Linked List
 * https://leetcode.com/problems/reverse-linked-list/
 * Time: O(N)  Space: O(1)
 */

public class P206ReverseLinkedList {

    public ListNode reverseList(ListNode head) {
        ListNode prev = null, cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }

    public ListNode reverseListV2(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode temp = head;
        while (head.next != null) {
            ListNode next = head.next.next;
            head.next.next = temp;
            temp = head.next;
            head.next = next;
        }
        head.next = null;
        return temp;
    }

    public ListNode reverseListV3(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode dummy = new ListNode();
        dummy.next = head;
        ListNode cur = head.next;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = dummy.next;
            dummy.next = cur;
            cur = next;
        }
        head.next = null;
        return dummy.next;
    }
}
