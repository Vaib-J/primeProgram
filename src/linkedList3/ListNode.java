package linkedList3;

public class ListNode {
    int val;
    ListNode next;
    ListNode prev;
    ListNode(int val){
        this.val = val;
        this.next = null;
    }
    ListNode(int val, ListNode next){
        this.val = val;
        this.next = next;
    }

    public static ListNode convertArr2LL(int[] arr) {
        ListNode newNode = new ListNode(arr[0]);
        ListNode temp = newNode;
        for(int i = 1; i < arr.length; i++){
            ListNode n = new ListNode(arr[i]);
            temp.next = n;
            temp = temp.next;
        }
        return newNode;
    }
}
