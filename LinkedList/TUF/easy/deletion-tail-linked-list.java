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
    public ListNode deleteTail(ListNode head) {
        //your code goes here

        if(head == null || head.next == null) return null;

        ListNode tmp = head;

        while(tmp.next.next != null){
            tmp = tmp.next;
        }

        tmp.next = null;

        return head;
    }
}