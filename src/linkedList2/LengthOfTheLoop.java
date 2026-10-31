package linkedList2;

public class LengthOfTheLoop {
    public int findLengthOfLoop(ListNode head) {
        if(head == null || head.next == null) return 0;

        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast ){
                return findLength(slow, fast);
            }
        }
        return 0;
    }
    private int findLength(ListNode slow, ListNode fast){
        int cnt = 1;
        fast = fast.next;
        while(slow != fast){
            cnt++;
            fast = fast.next;
        }
        return cnt;
    }
}
