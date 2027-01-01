package questions;

public class OddEvenLinkedList {

    /**
     * Definition for singly-linked list.
     * public class ListNode {
     *     int val;
     *     ListNode next;
     *     ListNode() {}
     *     ListNode(int val) { this.val = val; }
     *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
     * }
     */
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
    }
    class Solution {
        public ListNode oddEvenList(ListNode head) {
            if(head==null||head.next==null) return head;

            ListNode odd = head;
            ListNode oddHead=odd;
            ListNode even = head.next;
            ListNode evenHead=even;

            while(even!=null && even.next!=null){
                if(odd.next!=null){
                    odd.next=odd.next.next;
                    odd=odd.next;
                }
                if(even.next!=null){
                    even.next=even.next.next;
                    even=even.next;
                }
            }

            odd.next=evenHead;

            return oddHead;
        }
    }
}
