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
    public ListNode deleteMiddle(ListNode head) {
        ArrayList<ListNode> list = new ArrayList<>();
        while(head!=null){
            list.add(head);
            head = head.next;
        }
        ArrayList<ListNode> ans = new ArrayList<>();
        for(int i = 0; i<list.size(); i++){
            if(i == (list.size()/2)) continue;
            ans.add(list.get(i));
        }
        if(ans.size() == 0) return null;
        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;
         for(int i = 0; i<ans.size(); i++){
            temp.next = ans.get(i);
            temp = temp.next;
         }
         temp.next = null;
         return dummy.next;

    }
}