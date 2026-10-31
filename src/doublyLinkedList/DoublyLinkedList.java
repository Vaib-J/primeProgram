package doublyLinkedList;

public class DoublyLinkedList {

    public static void main(String[] args) {
        int[] a = {12, 5, 8, 7};
        Node head = ArrayToDLL(a);
//        head = deleteHead(head);
//        print(head);
//        head = deleteTail(head);
//        head = deleteKth(head, 4);
//        deleteNode(head.next.next.next);
        head = insertBeforeKthElement(head, 4,10);
        print(head);
    }

    static Node insertBeforeHead(Node head, int val){
        Node newNode = new Node(val, head, null);
        head.back = newNode;
        return newNode;
    }
    static Node insertBeforeTail(Node head, int val){
        if(head.next == null) {
            return insertBeforeHead(head, val);
        }
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        Node prev = tail.back;
        Node newNode = new Node(val, tail, prev);
        prev.next = newNode;
        tail.back = newNode;
        return head;
    }
    static Node insertBeforeKthElement(Node head, int k, int val){
        if(k == 1) {
            return insertBeforeHead(head, val);
        }
        Node temp = head;
        int cnt = 0;
        while(temp != null){
            cnt++;
            if(cnt == k) break;
            temp = temp.next;
        }
        Node prev = temp.back;
        Node newNode = new Node(val, temp, prev);
        prev.next = newNode;
        temp.back = newNode;
        return head;
    }
    static void insertBeforeNode(Node node, int val){
        Node prev = node.back;
        Node newNode = new Node( val, node, prev);
        prev.next = newNode;
        node.back = newNode;
    }
    static Node deleteHead(Node head){
        if(head == null || head.next == null){
            return null;
        }
        Node prev = head;
        head = head.next;
        head.back = null;
        prev.next = null;
        return head;
    }
    static Node deleteTail(Node head){
        if(head == null || head.next == null) return null;
        Node tail = head;
        while(tail.next != null){
            tail = tail.next;
        }
        Node prev = tail.back;
        prev.next = null;
        tail.back = null;
        return head;
    }
    static Node deleteKth(Node head, int k){
        Node temp = head;
        int cnt = 0;
        while(temp != null){
            cnt++;
            if(cnt == k){
                break;
            }
            temp = temp.next;
        }
        Node prev = temp.back;
        Node front = temp.next;
        if(prev == null && front == null) return null;
        else if (prev == null) return deleteHead(head);
        else if (front == null) return deleteTail(head);

        prev.next = front;
        front.back = prev;
        temp.back = null;
        temp.next = null;
        return head;
    }
    static void deleteNode(Node temp){
        Node prev = temp.back;
        Node front = temp.next;

        if(front == null){
            prev.next = null;
            temp.back = null;
            return;
        }
        prev.next = front;
        front.back = prev;
        temp.next = null;
        temp.back = null;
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
class Node {
    int data;
    Node next;
    Node back;

    Node(int data){
        this.data = data;
        this.next = null;
        this.back = null;
    }
    Node(int data, Node next, Node back){
        this.next = next;
        this.data = data;
        this.back = back;
    }
}
