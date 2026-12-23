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
    public ListNode middleNode(ListNode head) {
        int n=0;
        ListNode temp=head;
        ListNode temp2=head;
        while(temp!=null){
            temp=temp.next;
            n++;
        }
        if(n<=1){
            return head;
        }
        for(int i=0;i<(n/2);i++){
            temp2=temp2.next;
        }
        return temp2;
    }
}