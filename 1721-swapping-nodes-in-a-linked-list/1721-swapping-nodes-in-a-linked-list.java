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
        ListNode slow = head;
        
        // 1. Move fast pointer to the kth node from the beginning
        for (int i = 1; i < k; i++) {
            fast = fast.next;
        }
        
        // Save a reference to the kth node from the beginning
        ListNode firstK = fast;
        
        // 2. Move both fast and slow until fast reaches the last node.
        // When fast hits the end, slow will be at the kth node from the end.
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
