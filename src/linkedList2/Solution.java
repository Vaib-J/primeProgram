package linkedList2;

import java.util.HashMap;

public class Solution {
    public static void main(String[] args) {
        int[] a = {1,2,3,3,3,3,4};
    }
    //Brute Force O (n + n) space : O(n);
    public ListNode getIntersectionNodeBrute(ListNode headA, ListNode headB) {
        ListNode t1 = headA;
        ListNode t2 = headB;
        int n1 = 0, n2 = 0;
        while(t1 != null){
            n1++;
            t1 = t1.next;
        }
        while(t2 != null){
            n2++;
            t2 = t2.next;
        }
        if(n1 < n2){
            return collisionPoint(headA, headB, n2 - n1);
        } else {
            return collisionPoint(headB, headA, n1 - n2);
        }
    }
    private ListNode collisionPoint(ListNode headA, ListNode headB, int d){
        ListNode temp1 = headA;
        ListNode temp2 = headB;
        while(d != 0){
            d--;
            temp2 = temp2.next;
        }
        while(temp1 != temp2){
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        return temp1;
    }
    
}
