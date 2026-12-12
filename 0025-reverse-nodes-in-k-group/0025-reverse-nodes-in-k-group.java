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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        int len = 0;
      while(temp!=null){
        temp = temp.next;
        len++;
      }
      if(len<k) return head;

      ListNode curr = head;
      ListNode prev = null;
      ListNode next = null;
      int cnt = k;

      while(curr!=null && cnt>0){
        next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
        cnt--;
      }
    head.next = reverseKGroup(curr, k);
    return prev;
    }
}