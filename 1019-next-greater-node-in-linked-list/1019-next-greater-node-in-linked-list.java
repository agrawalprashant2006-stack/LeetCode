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
    public int[] nextLargerNodes(ListNode head) {
        ListNode temp = head;
        int len = 0;
        while(temp!=null){
            len++;
            temp = temp.next;
        }
        int ans[] = new int[len];
        for(int i = 0; i<len; i++){
            ans[i] = head.val;
            head = head.next;
        }
     int Ans[] = new int[len];
     for(int i = 0; i<len; i++){
        for(int j = i+1; j<len; j++){
            if(ans[j]>ans[i]){
                Ans[i] = ans[j];
                break;
            }
        }
     }
      
         return Ans;
    }
}