package linkedList2;

public class Node {
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
    Node(int data, Node next){
        this.next = next;
        this.data = data;
    }
}

class ArrayToLL {
    public static Node convertArr2LL(int[] arr) {
        Node newNode = new Node(arr[0]);
        Node temp = newNode;
        for(int i = 1; i < arr.length; i++){
            Node n = new Node(arr[i]);
            temp.next = n;
            temp = n;
        }
        return newNode;
    }
    public static void printLinkedList(Node head){
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println();
    }

}