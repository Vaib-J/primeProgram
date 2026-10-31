package linkedList3;

public class DeleteAllOccurrencesOfAKey {
    public ListNode deleteAllOccurrences(ListNode head, int target) {
        if(head == null) return head;
        if(head.next == null && head.val == target) return null;

        ListNode temp = head;

        while(temp != null) {
            if(temp.val == target){
                if(temp == head) head = head.next;

                ListNode nextNode = temp.next;
                ListNode prevNode = temp.prev;

                if(nextNode != null){
                    nextNode.prev = prevNode;
                }
                if(prevNode != null){
                    prevNode.next = nextNode;
                }

                temp = nextNode;
            } else{
                temp = temp.next;
            }
        }
        return head;
    }
}
