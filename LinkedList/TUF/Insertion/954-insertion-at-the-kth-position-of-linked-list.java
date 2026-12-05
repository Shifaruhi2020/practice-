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
    public ListNode insertAtKthPosition(ListNode head, int X, int K) {
        //YOUR CODE GOES HERE

        if(head == null){
            if(K == 1){
                return new ListNode(X);
            }
            else return null;
        }

        if(K == 1){
            ListNode tmp = new ListNode(X);
            tmp.next = head;
            return tmp;
        }

        int cnt = 0;
        ListNode tmp = head;

        while(tmp != null){
            cnt++;

            if(cnt == K - 1){

                ListNode node = new ListNode(X);
                node.next = tmp.next;
                tmp.next = node;
                break;
            }

            tmp = tmp.next;
        }
        
        return head;

    }
}