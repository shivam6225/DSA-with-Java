package questions;

public class SwapNodesInPair {


    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
    }
    class Solution {
        public ListNode swapPairs(ListNode head) {
            ListNode dummy=new ListNode(-1);

            dummy.next=head;

            ListNode prev=dummy;

            while((head!=null) && (head.next!=null)){
                ListNode first=head;
                ListNode second=head.next;

                prev.next=second;
                first.next=second.next;
                second.next=first;

                prev=first;
                head=first.next;
            }

            return dummy.next;
        }}

}
