// link for solution: https://www.youtube.com/watch?v=VaECK03Dz-g
// time: 26:33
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
    public ListNode deleteNodeWithValueX(ListNode head, int X) {
        //YOUR CODE GOES HERE

        if(head == null) return null;

        ListNode tmp = head;

        if(head.data == X){
            head = head.next;
            return head;
        }

        ListNode prev = null;

        while(tmp != null){

            if(tmp.data == X){
                prev.next = prev.next.next;
                break;
            }

            prev = tmp;
            tmp = tmp.next;
        }
        return head;
    }
}