package com.example.shirodemo;

/**
 * 反转链表的前N个节点
 */
public class ReverseFront {
    public static class ListNode {

        int val;
        ListNode next;
        public ListNode(int val) {

            this.val = val;
        }
    }

    /**
     * 递归实现
     * @param head
     * @return
     */
    //记录不需要反转的头节点
    public static ListNode successor=null;
    public static ListNode reverseRec(ListNode head,int n) {

        // 记录后半部分的起始节点，并返回新的头节点
        if (n == 1) {
            successor = head.next;
            return head;
        }
        // 以head.next为起点，反转前n-1个节点(每多一次递归，则反转的节点少一个)
        ListNode last = reverseRec(head.next,n-1);
        // 将当前节点的下一个节点的next指针指向当前节点
        head.next.next = head;
        // 将当前节点的next指针置为后驱节点
        head.next = successor;

        return last;
    }

    /**
     * 迭代实现
     * @param head
     * @return
     */
    public static ListNode reverseIte(ListNode head,int n) {

        // 链表为空或只有一个节点,则返回该节点
        if (head == null || head.next == null) {

            return head;
        }
        ListNode pre = null;
        ListNode cur = head;
        ListNode successor=null;
        int i = 1;
        // 遍历链表
        while (i <= n) {

            // 记录当前节点的下一个节点
            ListNode next = cur.next;
            // 反转当前节点的指针
            cur.next = pre;
            // 移动prev到当前节点
            pre = cur;
            // 移动curr到下一个节点
            cur = next;
            //记录后半部分的其实节点
            successor = next;
            i++;
        }
        //将反转之后的前半部分链表的next指针指向后半部分链表
        head.next = successor;
        return pre;
    }


    public static void main(String[] args) {

        ListNode head1 = new ListNode(1);
        ListNode head2 = new ListNode(2);
        ListNode head3 = new ListNode(3);
        ListNode head4 = new ListNode(4);
        head1.next = head2;
        head2.next = head3;
        head3.next = head4;
        head4.next = null;

        ListNode reverse = reverseRec(head1,3);
        //ListNode reverse = reverseIte(head1,2);

        while (reverse != null) {

            System.out.println(reverse.val);
            reverse = reverse.next;
        }
    }
}

