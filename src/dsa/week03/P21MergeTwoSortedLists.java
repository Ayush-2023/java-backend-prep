package dsa.week03;

/**
 * 21. Merge Two Sorted Lists
 * https://leetcode.com/problems/merge-two-sorted-lists/
 * Time: O(N + M)  Space: O(1)
 */

public class P21MergeTwoSortedLists {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode();
        ListNode cur1 = list1;
        ListNode cur2 = list2;
        ListNode cur = dummy;
        while(cur1 != null || cur2 != null) {
            if(cur1 == null) {
                while(cur2 != null) {
                    cur.next = cur2;
                    cur = cur.next;
                    cur2 = cur2.next;
                }
            }else if(cur2 == null) {
                while(cur1 != null) {
                    cur.next = cur1;
                    cur = cur.next;
                    cur1 = cur1.next;
                }
            } else {
                if(cur1.val < cur2.val) {
                    cur.next = cur1;
                    cur = cur.next;
                    cur1 = cur1.next;
                } else {
                    cur.next = cur2;
                    cur = cur.next;
                    cur2 = cur2.next;
                }
            }
        }
        return dummy.next;
    }

    public ListNode mergeTwoListsV2(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode();
        ListNode cur1 = list1;
        ListNode cur2 = list2;
        ListNode cur = dummy;
        while (cur1 != null && cur2 != null) {          // && instead of ||
            if (cur1.val < cur2.val) { cur.next = cur1; cur1 = cur1.next; }
            else                     { cur.next = cur2; cur2 = cur2.next; }
            cur = cur.next;                               // shared by both branches
        }
        cur.next = (cur1 != null) ? cur1 : cur2;          // attach the leftover in O(1)
        return dummy.next;
    }
}
