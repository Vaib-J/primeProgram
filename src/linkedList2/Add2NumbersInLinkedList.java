package linkedList2;

public class Add2NumbersInLinkedList {
    public static void main(String[] args) {
        int arr[] = {1,0,2,1,0,2,1};
        Node a = ArrayToLL.convertArr2LL(arr);
        ArrayToLL.printLinkedList(a);
        a = sortList(a);
        ArrayToLL.printLinkedList(a);

    }
    static Node sortList(Node head) {
        //YOUR CODE GOES HERE
        if(head == null || head.next == null) return head;
        Node zeroHead = new Node(-1);
        Node oneHead = new Node(-1);
        Node twoHead = new Node(-1);
        Node zero = zeroHead;
        Node one = oneHead;
        Node two = twoHead;
        Node temp = head;
        while(temp != null){
            if(temp.data == 0){
                zero.next = temp;
                zero = zero.next;
            } else if(temp.data == 1){
                one.next = temp;
                one = one.next;
            } else {
                two.next = temp;
                two = two.next;
            }
            temp = temp.next;
        }

        zero.next = (oneHead.next != null) ? oneHead.next : twoHead.next;
        one.next = two.next;
        two.next = null;

        return zeroHead.next;
    }
}
