package linkedList3;

import java.util.HashMap;
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
class CopyListWithRandomPointer {
    //Using hashing.
    public Node copyRandomListHash(Node head) {
        HashMap<Node, Node> mpp = new HashMap<>();

        Node temp = head;
        while(temp != null){
            mpp.put(temp, new Node(temp.val));
            temp = temp.next;
        }
        temp = head;

        while(temp != null){
            Node cur = mpp.get(temp);
            cur.next = mpp.get(temp.next);
            cur.random = mpp.get(temp.random);
            temp = temp.next;
        }

        return mpp.get(head);
    }
    public Node copyRandomList(Node head) {
        Node temp = head;

        while(temp != null){
            Node copy = new Node(temp.val);
            copy.next = temp.next;
            temp.next = copy;
            temp = temp.next.next;
        }
        temp = head;
        while(temp != null){
            Node copyNode = temp.next;
            if(temp.random != null) copyNode.random = temp.random.next;
            else copyNode.random = null;
            temp = temp.next.next;
        }
        Node dNode = new Node(-1);
        temp = head;
        Node res = dNode;
        while(temp != null){
            res.next = temp.next;
            temp.next = temp.next.next;
            res = res.next;
            temp = temp.next;
        }
        return dNode.next;
    }
}
