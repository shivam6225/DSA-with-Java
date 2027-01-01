package questions;

public class AddTwoNumbersII {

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
        public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
            l1=reverseList(l1);
            l2=reverseList(l2);

            ListNode l3=new ListNode(0);
            ListNode head=l3;
            int carry=0;

            while(l1!=null || l2!=null){
                int sum = carry;

                if(l1!=null){
                    sum+=l1.val;
                    l1=l1.next;
                }
                if(l2!=null){
                    sum+=l2.val;
                    l2=l2.next;
                }

                ListNode node=new ListNode(sum%10);
                carry=sum/10;
                l3.next=node;
                l3=l3.next;
            }

            if(carry>0){
                ListNode node=new ListNode(carry);
                l3.next=node;
            }

            return reverseList(head.next);

        }

        public ListNode reverseList(ListNode head){
            ListNode prev=null;
            ListNode temp;

            while(head!=null){
                temp=head.next;
                head.next=prev;
                prev=head;
                head=temp;
            }

            return prev;
        }
    }
}
