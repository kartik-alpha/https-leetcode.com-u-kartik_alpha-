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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode fast = head;
        
      
        for (int i = 1; i < k; i++) {
            fast = fast.next;
        }

        ListNode firstK = fast;
        ListNode slow = head;
        
        
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        
        // 3. Swap the values of the two target nodes
        int temp = firstK.val;
        firstK.val = slow.val;
        slow.val = temp;
        
        return head;
    }
}
