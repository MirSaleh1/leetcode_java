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
    public boolean isPalindrome(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;

        if(head.next==null)return true; 
        while(slow!=null && fast!=null && fast.next!=null ){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode p=reverse(slow);
        slow.next=null;
        ListNode p2=head;
        boolean done=false;
        while(p!=null && p2!=null){
            if(p2.val==p.val){
                done=true;
                p=p.next;
                p2=p2.next;
                continue;
            }
            else{
                done=false;
                return done;
            }
        }
        return done;


    }
public static ListNode reverse(ListNode rev){
    ListNode prev=null;
    ListNode current=rev;

    while(current!=null){
        ListNode newNext=current.next;
        current.next=prev;
        prev=current;
        current=newNext;

    }
    return prev;
}


}
