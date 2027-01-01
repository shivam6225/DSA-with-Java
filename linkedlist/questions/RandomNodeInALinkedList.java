package questions;

import java.util.Random;

public class RandomNodeInALinkedList {

    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
    }

    class Solution {

        int length=0;
        ListNode head;

        public Solution(ListNode head) {
            this.head=head;
            ListNode node = head;
            while(node!=null){
                node=node.next;
                length++;
            }
        }

        public int getRandom() {
            Random rand = new Random();
            int idx=rand.nextInt(length);

            return getElementAtIndex(idx);
        }

        private int getElementAtIndex(int idx){
            if(idx<0 || idx>=length) return -1;

            ListNode node=head;

            while(idx>0){
                node=node.next;
                idx--;
            }

            return node.val;
        }
    }
}
