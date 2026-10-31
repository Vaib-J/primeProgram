package linkedList;

public class LinkedList {
//    public static void main(String[] args) {
//        Node<Integer> head = new Node<>(1);
//        Node<Integer> n1 = new Node<>(2);
//        Node<Integer> n2 = new Node<>(5);
//        Node<Integer> n3 = new Node<>(8);
//
//        head.next = n1;
//        n1.next = n2;
//        n2.next = n3;
//        printLinkedList(head);
//        System.out.println();
//        insertInLinkedList(2, 4, head);
//        printLinkedList(head);
//        System.out.println();
//        int[] arr = {12,5,6,8};
//        head = convertArr2LL(arr);
//        printLinkedList(head);
//
//        Node temp = head;
//        while(temp != null){
//            System.out.println(temp.data + " ");
//            temp = temp.next;
//        }
//        // Length of LL
//
//    }
//    public static boolean checkIfPresent(Node head, int val){
//        Node<Integer> temp = head;
//        while(temp != null){
//            temp = temp.next;
//            if(temp.data == val){
//                return true;
//            }
//        }
//        return false;
//    }
//
//    public static int lengthOfLL(Node head){
//        int cnt = 0;
//         Node temp = head;
//         while (temp != null) {
//             cnt++;
//             temp = temp.next;
//         }
//         return cnt;
//    }
//    public static Node convertArr2LL(int[] arr) {
//        Node<Integer> head = new Node<>(arr[0]);
//        Node mover = head;
//        for(int i = 0; i < arr.length; i++){
//            Node temp = new Node(arr[i]);
//            mover.next = temp;
//            mover = temp;
//        }
//        return head;
//    }
//    public static void printLinkedList(Node head){
//        Node<Integer> temp = head;
//        while(temp != null) {
//            System.out.print(temp.data + " -> ");
//            temp = temp.next;
//        }
//    }
//
//    public static Node insertInLinkedList(int pos, int data, Node<Integer> head){
//        Node<Integer> newNode = new Node<>(data);
//
//        if(pos == 0) {
//            newNode.next = head;
//            return newNode;
//        }
//        Node<Integer> temp = head;
//        for(int i = 0; i < pos - 1; i++){
//            temp = temp.next;
//        }
//
//
//        newNode.next = temp.next;
//        temp.next = newNode;
//
//        return head;
//    }
//
//    public static Node deleteFromLinkedList(int pos, Node<Integer> head){
//        Node<Integer> temp = head;
//        if(pos == 0){
//            return head.next;
//        }
//
//        for(int i = 0; i < pos - 1; i++){
//            temp = temp.next;
//        }
//        temp.next = temp.next.next;
//        return head;
//    }
}

class Node<E> {
    E data;
    Node<E> next;

    Node(E data, Node<E> next){
        this.data = data;
        this.next = next;
    }
    Node(E data){
        this.data = data;
        this.next = null;
    }
    Node() {
        this.next = null;
    }
}
