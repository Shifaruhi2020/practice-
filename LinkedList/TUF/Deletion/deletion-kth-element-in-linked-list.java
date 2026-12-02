/*
// link to the solution: https://www.youtube.com/watch?v=VaECK03Dz-g
// time : 21:29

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
    public ListNode deleteKthNode(ListNode head, int k) {
        // Your code goes here

        if(head == null) return null;

        ListNode tmp = head;

        if(k == 1){
            head = head.next;
            return head;
        }

        int cnt = 0;
        ListNode prev = null;

        while(tmp != null){
            cnt++;

            if(cnt == k){
                prev.next = prev.next.next;
                break;
            }

            prev = tmp;
            tmp = tmp.next;
        }
        return head;
    }
}