package questions;

public class RemoveLinkedListElements {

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
        public ListNode removeElements(ListNode head, int val) {
            if(head==null){
                return head;
            }
            ListNode temp=new ListNode(0);
            temp.next=head;
            ListNode ptr=head;
            ListNode prev=temp;

            while(ptr!=null){
                if(ptr.val==val){
                    prev.next=ptr.next;
                }
                else{
                    prev=ptr;
                }
                ptr=ptr.next;
            }

            return temp.next;
        }
    }
}
