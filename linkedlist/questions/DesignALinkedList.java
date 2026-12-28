package questions;

public class DesignALinkedList {
    class MyLinkedList {

        Node head;
        Node tail;
        int length;

        public class Node{
            int val;
            Node next;

            public Node(int val){
                this.val=val;
            }
        }

        public MyLinkedList() {
            head=null;
            tail=null;
            length=0;
        }

        public int get(int index) {
            Node node=head;
            while(node!=null && index>0){
                node=node.next;
                index--;
            }
            return node!=null?node.val:-1;
        }

        public void addAtHead(int val) {
            Node node=new Node(val);
            node.next=head;
            head=node;
            if(tail==null){
                tail=node;
            }
            length++;
        }

        public void addAtTail(int val) {
            if(head==null){
                addAtHead(val);
                return;
            }
            Node node=new Node(val);
            tail.next=node;
            tail=node;
            length++;
        }

        public void addAtIndex(int index, int val) {
            if(index==0){
                addAtHead(val);
                return;
            }
            if(index==length){
                addAtTail(val);
                return;
            }
            if(index>length){
                return;
            }

            Node prev=head;
            while(index>1){
                prev=prev.next;
                index--;
            }
            Node after = prev.next;
            Node node=new Node(val);
            prev.next=node;
            node.next=after;
            length++;
        }

        public void deleteAtIndex(int index) {
            if(index>=length){
                return;
            }
            if(index==0){
                head=head.next;
                if(head==null){
                    tail=null;
                }
                length--;
                return;
            }

            Node prev=head;
            while(index>1){
                prev=prev.next;
                index--;
            }
            prev.next=prev.next.next;
            if(prev.next==null){
                tail=prev;
            }
            length--;
        }
    }

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */

}
