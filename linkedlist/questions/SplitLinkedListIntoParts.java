package questions;

public class SplitLinkedListIntoParts {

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
        public ListNode[] splitListToParts(ListNode head, int k) {
            int length=0;

            ListNode node=head;

            while(node!=null){
                node=node.next;
                length++;
            }

            int n=length/k;
            int c=length%k;

            ListNode[] list=new ListNode[k];

            for(int i=0;i<k;i++){
                int len=0;
                len=n;
                if(c>0){
                    len+=1;
                    c--;
                }
                ListNode dummy=new ListNode(0);
                ListNode curr=dummy;
                for(int j=0;j<len;j++){
                    curr.next=head;
                    head=head.next;
                    curr=curr.next;
                }
                if(curr!=null){
                    curr.next=null;
                }

                list[i]=dummy.next;
            }


            return list;

        }
    }
}
