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
    public ListNode partition(ListNode head, int x) {

     ListNode greatHead = new ListNode(-1);
     ListNode greatTail = greatHead;

     ListNode lessHead = new ListNode(-1);
     ListNode lessTail = lessHead;

     ListNode temp = head;

     while(temp != null) {

        if(temp.val < x) {

            // add half value smaller than x

            ListNode InsertValue = temp;
            temp = temp.next;
            InsertValue.next = null;
            lessTail.next = InsertValue;
            lessTail = InsertValue;

        }
        else {

             ListNode InsertValue = temp;
            temp = temp.next;
            InsertValue.next = null;
            greatTail.next  = InsertValue;
            greatTail = InsertValue;

        }
     }

     //combine both of value 
     lessTail.next = greatHead.next;
     greatTail.next = null;

     lessHead = lessHead.next;

     return lessHead;

        
    }
}