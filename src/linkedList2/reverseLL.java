package linkedList2;

public class reverseLL {

    //Iterative Approach O(n) TC
    public static ListNode reverseList(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode temp = head;
        ListNode prev = null;

        while(temp != null) {
            ListNode front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;

        }

        return prev;
    }

    public static ListNode reverseListRecursion(ListNode head){
        if(head == null || head.next == null) return head;
        ListNode newHead = reverseListRecursion(head.next);
        ListNode front = head.next;
        front.next = head;
        head.next = null;
        return newHead;
    }

}
