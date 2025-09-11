/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 *///reverse List taks
class Solution {
    public ListNode reverseList(ListNode head) {

    ListNode prev=null;
    ListNode reverse=head;
    while(reverse!=null ){
        ListNode nextRev= reverse.next;

        reverse.next=prev;
        prev=reverse;
        reverse=nextRev;


    }
    return prev;
    
    
  }
}
