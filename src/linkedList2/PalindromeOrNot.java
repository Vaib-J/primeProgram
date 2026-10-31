package linkedList2;

public class PalindromeOrNot {

    public boolean isPalindrome(ListNode head) {
        if(head == null || head.next == null) return true;
        ListNode slow = head, fast = head;

        while(fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode newNode = reverse(slow.next);
        ListNode first = head;
        ListNode second = newNode;
        while(second != null) {
            if(first.val != second.val){
                reverse(newNode);
                return false;
            }
            first = first.next;
            second = second.next;
        }
        reverse(newNode);
        return true;
    }
    private ListNode reverse(ListNode head){
        return reverseLL.reverseList(head);
    }
}
