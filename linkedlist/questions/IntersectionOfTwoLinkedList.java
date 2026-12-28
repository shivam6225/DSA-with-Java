package questions;

import java.util.*;

public class IntersectionOfTwoLinkedList {

    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
    }

    /**
     * Definition for singly-linked list.
     * public class ListNode {
     *     int val;
     *     ListNode next;
     *     ListNode(int x) {
     *         val = x;
     *         next = null;
     *     }
     * }
     */
    public class Solution {
        public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
            Set<ListNode> nodesB = new HashSet<>();

            while(headB!=null){
                nodesB.add(headB);
                headB=headB.next;
            }

            while(headA!=null){
                if(nodesB.contains(headA)){
                    return headA;
                }

                headA=headA.next;
            }

            return null;
        }
    }
}
