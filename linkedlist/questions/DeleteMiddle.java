package questions;

public class DeleteMiddle {

    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
    }
    class Solution {
        public ListNode deleteMiddle(ListNode head) {
            if(head.next==null) return null;

            ListNode slow=head;
            ListNode fast=head.next.next;
            while(fast!=null && fast.next!=null){
                slow=slow.next;
                fast=fast.next.next;
            }

            slow.next=slow.next.next;

            return head;
        }
    }
}
