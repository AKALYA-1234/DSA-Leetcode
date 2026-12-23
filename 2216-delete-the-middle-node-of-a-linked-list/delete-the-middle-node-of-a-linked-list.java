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
    public ListNode deleteMiddle(ListNode head) {
        ListNode temp=head;
        ListNode temp2=head;
        int n=0;
        while(temp!=null){
            n+=1;
            temp=temp.next;
        }
        if(n<=1){
            return null;
        }
        for(int i=0;i<(n/2)-1;i++){
            temp2=temp2.next;
        }
        temp2.next=temp2.next.next;
        return head;
    }
}