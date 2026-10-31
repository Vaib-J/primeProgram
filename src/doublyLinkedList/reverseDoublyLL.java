package doublyLinkedList;

public class reverseDoublyLL {
    public static void main(String[] args) {
        int[] a = {12, 5, 8, 7};
        Node head = ArrayToDLL(a);
        print(head);
        head = reverseDLL(head);
        print(head);
    }

    static Node reverseDLL(Node head){
        if(head == null && head.next == null) return head;
        Node last = head.back;
        Node current = head;
        while(current != null){
            last = current.back;
            current.back = current.next;
            current.next = last;
            current = current.back;
        }
        return last.back;
    }

    static Node ArrayToDLL(int[] arr){
        if(arr.length == 0) return null;
        Node head = new Node(arr[0]);
        Node prev = head;
        for(int i = 1; i < arr.length; i++)
        {
            Node newNode = new Node(arr[i], null, prev);
            prev.next = newNode;
            prev = prev.next;
        }
        return head;
    }
    static void print(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
