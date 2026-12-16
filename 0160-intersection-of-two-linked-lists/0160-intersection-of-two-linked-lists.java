/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if(headA == null || headB == null) {
            return null;
        }

        ListNode a = headA;
        ListNode b = headB;

        while(a != null  && b != null) {
            a = a.next;
            b = b.next;

        }
            if(a == null) {
                 int extrA = 0;
                 while(b != null) {
                    extrA++;
                    b = b.next;
                 }
                 while(extrA-- > 0) {
                    headB = headB.next;
                 }
               }
                 else {

                     int extrB = 0;
                 while(a != null) {
                    extrB++;
                    a = a.next;
                 }
                 while(extrB-- > 0) {
                    headA = headA.next;
                 }

                 }


                 while(headA != null && headB != null) {
                    if(headA == headB) {
                        return headA;
                    }
                    
                        headA = headA.next;
                        headB = headB.next;
                    }
                 
            
            
        return null;
    }
}