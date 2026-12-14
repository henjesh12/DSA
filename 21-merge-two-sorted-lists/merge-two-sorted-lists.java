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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
          ListNode tail = dummy;
         
         while(list1!=null && list2!=null){
             
                    if(list1.val < list2.val){
                        ListNode next1 = list1.next;
                        tail.next=list1;
                        list1=next1;
                        tail=tail.next;
                    } else{
                        ListNode next2 = list2.next;
                        tail.next= list2;
                        list2=next2;
                        tail=tail.next;
                    }
         }
             while(list1!=null){
                tail.next = list1;
                list1=list1.next;
                tail=tail.next;
             }
             while(list2!=null){
                tail.next = list2;
                list2= list2.next;
                tail=tail.next;
             }
        
         return dummy.next;
    }
}