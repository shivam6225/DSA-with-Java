package questions;

public class MergeInBetweenLinkedLists {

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
        public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
            ListNode curr=list1;
            ListNode prev=null;

            for(int i=0;i<a;i++){
                prev=curr;
                curr=curr.next;
            }

            for(int i=a;i<=b;i++){
                curr=curr.next;
            }

            prev.next=list2;


            while(prev.next!=null){
                prev=prev.next;
            }

            prev.next=curr;

            return list1;
        }
    }
}
