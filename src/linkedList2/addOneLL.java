package linkedList2;

public class addOneLL {
    public ListNode addOne(ListNode head){
        head = reverse(head);

        int carry = 1;
        ListNode temp = head;

        while(temp != null){
            temp.val = (temp.val + carry);
            if(temp.val < 10){
                carry = 0;
                break;
            }
            else {
                temp.val = 0;
            }
            temp =temp.next;
        }

        if(carry == 1) {
            ListNode extra = new ListNode(carry);
            head = reverse(head);
            extra.next = head;
            return extra;
        }
        return reverse(head);
    }



    private ListNode reverse(ListNode head){
        if(head == null || head.next == null) return head;
        ListNode newNode = reverse(head.next);
        ListNode front = head.next;
        front.next = head;
        head.next = null;
        return newNode;
    }
    //Time O(N), auxiliary space O(N)
    public ListNode RecursionAddOne(ListNode head) {
        ListNode temp = head;
        int carry = addOneRecursion(temp);
        if(carry == 1){
            ListNode newNode = new ListNode(1);
            newNode.next = head;
            return newNode;
        }
        return head;
    }
    //Recursion
    public int addOneRecursion(ListNode head){
        if(head == null ) return  1;
        int carry = addOneRecursion(head.next);
        head.val += carry;
        if(head.val < 10) return 0;
        head.val = 0;
        return  1;
    }
}
