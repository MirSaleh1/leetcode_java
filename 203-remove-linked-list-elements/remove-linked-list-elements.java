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
class Solution {
    public ListNode removeElements(ListNode head, int val) {
        ListNode list=head;
        ListNode dumb=new ListNode(0);
        dumb.next=head;
        ListNode current=dumb;

        while(list!=null){

            if(list.val==val){
                current.next=list.next;
            }
            else{
                current=list;
            }
            list=list.next;
        }
     return dumb.next;   
    }

    
}