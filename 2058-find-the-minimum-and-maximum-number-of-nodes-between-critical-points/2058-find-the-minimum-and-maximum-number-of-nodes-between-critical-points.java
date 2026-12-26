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
    public int[] nodesBetweenCriticalPoints(ListNode head) {

        if(head == null) {
            return new int[]{-1,-1};
        }

        ListNode prev = head;
        ListNode curr = head.next;
        int i = 1;

        List<Integer> criPoint = new ArrayList<>();

        while(curr != null && curr.next != null) {
            if(curr.val > prev.val && curr.val  > curr.next.val) {
                criPoint.add(i);
            }
              if(curr.val < prev.val && curr.val  < curr.next.val) {
                criPoint.add(i);
            }

            prev = prev.next;
            curr = curr.next;
            i = i + 1;
        }

        if(criPoint.size() < 2) {
            return new int[]{-1,-1};
        }

        int minDist = Integer.MAX_VALUE;

        for(int j = 1; j < criPoint.size();j++ ) {
            minDist = Math.min(minDist , criPoint.get(j) - criPoint.get(j-1));
        }

        int maxDist = criPoint.get(criPoint.size() - 1) - criPoint.get(0);

        return new int[]{minDist,maxDist};
        
    }
}