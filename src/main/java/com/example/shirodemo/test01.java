package com.example.shirodemo;


public class test01 {
    public static class ListNode {

        int val;
        ListNode next;
        public ListNode(int val) {

            this.val = val;
        }
    }

    //做一个链表反转，使用递归的来实现

    public static void main(String[] args) {

        ListNode head1 = new ListNode(1);
        ListNode head2 = new ListNode(2);
        ListNode head3 = new ListNode(3);
        ListNode head4 = new ListNode(4);
        head1.next = head2;
        head2.next = head3;
        head3.next = head4;
        head4.next = null;

        ListNode reverse = reverseRec(head1);
        //ListNode reverse = reverseIte(head1);

        while (reverse != null) {

            System.out.println(reverse.val);
            reverse = reverse.next;
        }

    }


    private static ListNode reverseRec(ListNode head){
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = reverseRec(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;

    }

    //做一个链表反转，使用迭代的来实现
    private static ListNode reverseList(ListNode head){
        if (head == null || head.next == null) {
            return head;
        }
        ListNode pre = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = pre;
            pre = cur;
            cur = next;
        }
        return pre;
    }
}
