/*
Definition of singly linked list:
class ListNode{
    public int data;
    public ListNode next;
    ListNode() { data = 0; next = null; }
    ListNode(int x) { data = x; next = null; }
    ListNode(int x, ListNode next) { data = x; this.next = next; }
}
*/

class Solution {
    public ListNode insertBeforeX(ListNode head, int X, int val) {
        //YOUR CODE GOES HERE

        if(head == null) return null;

        if(head.data == X){
            ListNode node = new ListNode(val);
            node.next = head;
            return node;
        }

        ListNode tmp = head;

        while(tmp.next != null && tmp.next.data != X){
            tmp = tmp.next;
        }

        if(tmp.next != null){
            ListNode node = new ListNode(val);
            node.next = tmp.next;
            tmp.next = node;
        }     

        return head;
}
}