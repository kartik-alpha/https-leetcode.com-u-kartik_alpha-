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
    public static ListNode  reverseList(ListNode head)  {

        ListNode prev = null;
        ListNode curr = head;

        while(curr != null) {
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }
        return prev;

    }

    public ListNode doubleIt(ListNode head) {

        // reverse ll 
        head = reverseList(head);

        //create new list dummy 
        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        // do some math
        ListNode temp = head;
        int carry = 0;

        while(temp != null) {
            int value = temp.val;
            int sum = value + value + carry;
            int digit = sum%10;

            // add this node in dummy 
            curr.next = new ListNode(digit);
            curr = curr.next;
            carry = sum/10;
            temp = temp.next;
        }

        // extra condition
        if(temp == null && carry !=  0 ) {
            curr.next = new ListNode(carry);
        }
        // again reverse

        dummy = dummy.next;
        head = reverseList(dummy);
        return head; 


        
    }
}