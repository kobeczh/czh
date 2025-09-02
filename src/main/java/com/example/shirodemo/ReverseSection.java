package com.example.shirodemo;

/**
 * 反转链表区间[m,n]中的元素
 */
public class ReverseSection {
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
    public static ListNode reverseRecN(ListNode head,int n) {

        // 记录后半部分的起始节点，并返回新的头节点
        if (n == 1) {

            successor = head.next;
            return head;
        }
        // 以head.next为起点，反转前n-1个节点(每多一次递归，则反转的节点少一个)
        ListNode last = reverseRecN(head.next,n-1);
        // 将当前节点的下一个节点的next指针指向当前节点
        head.next.next = head;
        // 将当前节点的next指针置为后驱节点
        head.next = successor;

        return last;
    }

    /**
     * 递归实现
     * @param head
     * @return
     */
    public static ListNode reverseRec(ListNode head,int m,int n) {

        //m如果==1，则说明需要反转前n个节点
        if(m == 1){

            return reverseRecN(head,n);
        }
        // 前进到反转的起点触发基线线条件

        head.next = reverseRec(head.next,m-1,n-1);
        return head;
    }


    /**
     * 迭代实现
     * @param head
     * @return
     */
    public static ListNode reverseIte(ListNode head,int m,int n) {

        // 链表为空或只有一个节点,则返回该节点
        if (head == null || head.next == null) {

            return head;
        }
        ListNode pre = null;
        ListNode cur = head;
        ListNode nodem1=null;
        ListNode nodem=null;
        int i = 1;
        // 遍历链表
        while (i <= n ) {

            // 记录当前节点的下一个节点
            ListNode next = cur.next;
            //记录m-1位置的节点
            if(i == m-1){

                nodem1=cur;
            }
            //记录m位置的节点
            if(i == m){

                nodem=cur;
            }
            //反转区间中的元素
            if(i>=m){

                // 反转当前节点的指针
                cur.next = pre;
            }
            // 移动prev到当前节点
            pre = cur;
            // 移动curr到下一个节点
            cur = next;

            if(i == n){

                //将反转区间的第一个元素的指针指向后半部分链表
                nodem.next = next;
                //将半部分链表的指针指向反转区间的最后一个元素
                nodem1.next = pre;
            }
            i++;
        }
        return head;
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

        ListNode reverse = reverseRec(head1,2,4);
        //ListNode reverse = reverseIte(head1,2,4);

        while (reverse != null) {

            System.out.println(reverse.val);
            reverse = reverse.next;
        }
    }
}

