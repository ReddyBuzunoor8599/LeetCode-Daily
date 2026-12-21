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
        ListNode temp1=head;
        ListNode temp2=head;
        ListNode temp3=head;


        int count=1;
        while(temp1.next!=null){
            count+=1;
            temp1=temp1.next;
        }
        for(int i=1;i<k;i++){
            temp2=temp2.next;
        }
        
        for(int i=1;i<=(count-k);i++){
            temp3=temp3.next;
        }
        int val=temp2.val;
        temp2.val=temp3.val;
        temp3.val=val;

        return head;
    }
}