//package linkedList;
//
//public class MyLinkedList {
//    Node<Integer> head;
//    int size;
//    MyLinkedList(){
//        this.head = null;
//        this.size = 0;
//    }
//
//    public void insertNode(int data, int position){
//        if(position>size+1 || position <= 0){
//            System.out.println("Wrong input");
//            return;
//        }
//        // head
//        if(position==1){
//            insertHead(data);
//        } else if(position==size+1){
//            insertTail(data);
//        } else {
//            int counter=1;
//            Node<Integer> newNode = new Node<>(data);
//            Node<Integer> temp = head;
//            while (counter<position-1 && temp!=null){
//                counter++;
//                temp = temp.next;
//            }
//            newNode.next = temp.next;
//            temp.next = newNode;
//            size++;
//        }
//        System.out.println("Insertion successful at position " + position);
//    }
//
//    public void insertHead(int data){
//        Node<Integer> newNode = new Node<>(data);
//        if(head==null){
//            head = newNode;
//            System.out.println("Insertion at head is successful");
//            size++;
//            return;
//        }
//        newNode.next = head;
//        head = newNode;
//        System.out.println("Insertion at head is successful");
//        size++;
//    }
//
//    public void insertTail(int data){
//        Node<Integer> newNode = new Node<>(data);
//        if(head==null){
//            head = newNode;
//            System.out.println("Insertion at tail is successful");
//            size++;
//            return;
//        }
//        Node<Integer> temp = head;
//        while (temp.next!=null){
//            temp = temp.next;
//        }
//        temp.next = newNode;
//        System.out.println("Insertion at head is successful");
//        size++;
//    }
//
//    public void deleteHead(){
//        if(head==null){
//            System.out.println("Linked list is empty");
//            return;
//        }
//        Node<Integer> temp = head;
//        head = head.next;
//        temp.next = null;
//        System.out.println("Deletion at head is successful");
//        size--;
//    }
//
//    public void deleteTail(){
//        if(head==null){
//            System.out.println("Linked list is empty");
//            return;
//        }
//        if(head.next==null){
//            head = null;
//            size--;
//            System.out.println("Deletion at tail is successful");
//            return;
//        }
//        Node<Integer> temp = head;
//        Node<Integer> prev = null;
//        while (temp.next!=null){
//            prev = temp;
//            temp = temp.next;
//        }
//        prev.next = null;
//        System.out.println("Deletion at tail is successful");
//        size--;
//    }
//
//    public void deleteNode(int position){
//        if(position>size || position <= 0){
//            System.out.println("Wrong input");
//            return;
//        }
//        // head
//        if(position==1){
//            deleteHead();
//        } else if(position==size){
//            deleteTail();
//        } else {
//            int counter=1;
//            Node<Integer> prev = null;
//            Node<Integer> temp = head;
//            while (counter<position && temp!=null){
//                counter++;
//                prev = temp;
//                temp = temp.next;
//            }
//            prev.next = temp.next;
//            temp.next = null;
//            size--;
//            System.out.println("Deletion successful at position " + position);
//        }
//
//}
//
//class Node<T> {
//    T data;
//    Node<T> next;
//
//    Node() {
//        next = null;
//    }
//    Node(T data) {
//        this.data = data;
//        this.next = null;
//    }
//    Node(T data, Node<T> next) {
//        this.data = data;
//        this.next = next;
//    }
//}