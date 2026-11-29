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
    public boolean isPalindrome(ListNode head) {
        ListNode current= head;
        int size=1;
        while(current.next!=null){
            current = current.next;
            size++;
        }
       int arr[] = new int[size];
       current = head;
       for(int i=0;i<arr.length;i++){
        arr[i]=current.val;
        current = current.next;
       }
       int n = arr.length;
       for(int i=0;i<n/2;i++){
        if(arr[i] != arr[n-i-1]){
           return false;
        }
       }
       return true;
    }
}