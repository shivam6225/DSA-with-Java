package questions;

public class DeleteNodeInALinkedList {

    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
    }
    class Solution {
        public void deleteNode(ListNode node) {
            ListNode temp=node.next;

            while(temp.next!=null){
                node.val=temp.val;
                node=node.next;
                temp=temp.next;
            }

            node.val=temp.val;
            node.next=null;
        }
    }
}
