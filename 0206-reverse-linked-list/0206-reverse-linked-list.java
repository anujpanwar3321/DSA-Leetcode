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
   ListNode reversell(ListNode curr,ListNode prev){
        if(curr==null){
            return prev;
        }
        ListNode forward=curr.next;
        curr.next=prev;
        prev=curr;
        curr=forward;
        ListNode ans=reversell(curr,prev);
        return ans;
    }
    public ListNode reverseList(ListNode head) {
        if(head==null){
            return null;
        }
        ListNode prev=null;
        ListNode curr=head;
        ListNode ans=reversell(curr,prev);
        return ans;
    }
}