package linkedList;

public class DeletionAnsInsertionInLL {
    public static void main(String[] args) {
        int[] arr = {12,5,8,7};
        Node<Integer> head = converArr2LL(arr);
        printLinkedList(head);
//        head = removesHead(head);
//        printLinkedList(head);
//        head = removeTail(head);
//        head = removeK(head , 4);
        head = removeElement(head, 5);
        printLinkedList(head);
        head = insertHead(head, 5);
        printLinkedList(head);
        head = insertTail(head, 22);
        printLinkedList(head);
        head = insertK(head, 1, 4);
        printLinkedList(head);
        head = insertBeforeValue(head, 100, 8);
        printLinkedList(head);
    }
    static Node<Integer> insertHead(Node<Integer> head, int el){
//        Node<Integer> temp = new Node<>(el, head);
//        return temp;
        return new Node<>(el, head);
    }
    static Node<Integer> insertTail(Node<Integer> head, int el){
        Node<Integer> temp = new Node<>(el);
        Node<Integer> t = head;
        while(t.next != null){
            t = t.next;
        }
        t.next = temp;
        return head;
    }
    static Node<Integer> insertK(Node<Integer> head, int el, int k){
        if(head == null) {
            if(k == 1) return new Node<Integer>(el);
            else return head;
        }
        if(k == 1) return new Node<>(el, head);

        int cnt = 0;
        Node<Integer> newNode = new Node<>(el);
        Node<Integer> temp = head;
        while(temp != null){
            cnt++;
            if(cnt == k - 1){
                newNode.next = temp.next;
                temp.next = newNode;
                break;
            }
            temp = temp.next;
        }
        return head;
    }

    static Node<Integer> insertBeforeValue(Node<Integer> head, int el, int val){
        if(head == null) {
            return null;
        }
        if(head.data == val) return new Node<>(el, head);

        Node<Integer> newNode = new Node<>(el);
        Node<Integer> temp = head;
        while(temp != null){
            if(temp.next.data == val){
                newNode.next = temp.next;
                temp.next = newNode;
                break;
            }
            temp = temp.next;
        }
        return head;
    }
    static Node<Integer> removesHead(Node<Integer> head) {
        if(head == null) return null;
        return head.next;
    }

    static Node<Integer> removeTail(Node<Integer> head) {
        if(head == null || head.next == null) return null;
        Node<Integer> temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next = null;
        return head;
    }

    static Node removeK(Node head, int k){
        //Not Zero based indexing
        if(head == null) return head;
        if(k == 1) {
            return head.next;
        }
        int cnt = 0;
        Node temp = head;
        Node prev = null;

        while(temp != null){
            cnt++;
            if(cnt == k) {
                prev.next = prev.next.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }

        return head;
    }


    //Remove Element using Value
    static Node<Integer> removeElement(Node<Integer> head, int el){
        if(head == null) return head;
        if(el == head.data) {
            return head.next;
        }

        int cnt = 0;
        Node<Integer> temp = head;
        Node<Integer> prev = null;

        while(temp != null){
            if(el == temp.data) {
                prev.next = prev.next.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }

        return head;
    }
    private static Node<Integer> converArr2LL(int[] arr) {
        Node<Integer> newNode = new Node<>(arr[0]);
        Node<Integer> temp = newNode;
        for(int i = 1; i < arr.length; i++){
            Node<Integer> n = new Node<>(arr[i]);
            temp.next = n;
            temp = n;
        }
        return newNode;
    }
    public static void printLinkedList(Node head){
        Node<Integer> temp = head;
        while(temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println();
    }
}
