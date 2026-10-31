package linkedList3;

import java.util.PriorityQueue;


public class MergeKSortedLists {
    public ListNode mergeKLists(ListNode[] lists){
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a.val, b.val));


        for (ListNode head : lists) {
            // Empty lists provide no heap candidate.
            if (head != null) {
                minHeap.offer(head);
            }
        }

        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;
        while(!minHeap.isEmpty()){
            ListNode smallest =minHeap.poll();
            tail.next = smallest;
            tail = tail.next;
            if(smallest.next != null){
                minHeap.offer(smallest.next);
            }
        }

        tail.next = null;
        return  dummy.next;
    }
}
