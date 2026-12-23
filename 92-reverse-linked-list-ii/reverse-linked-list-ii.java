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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        if(left==right){
            return head;
        }
        ListNode prevLeft=dummy;
         for(int i=1;i<left;i++){
            prevLeft=prevLeft.next;
         }
        ListNode curr=prevLeft.next;
        ListNode prev=null;
        for(int i=left;i<=right;i++){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        ListNode nextRight=prevLeft.next;
        prevLeft.next=prev;
        nextRight.next=curr;
        return dummy.next;
    }
}