package questions;

public class SwappingNodesInLinkedList {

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
        public ListNode swapNodes(ListNode head, int k) {
            int len=0;
            ListNode node=head;
            ListNode node1=null;
            ListNode node2=null;

            while(node!=null){
                len++;
                if(node2!=null){
                    node2=node2.next;
                }
                if(len==k){
                    node1=node;
                    node2=head;
                }
                node=node.next;
            }

            int temp=node1.val;
            node1.val=node2.val;
            node2.val=temp;

            return head;
        }
    }
}
