class Node {
    int data;
    Node next;

    Node(int data, Node next) {
        this.data = data;
        this.next = next;
    }
}

public class LL7 {
    public static void main(String[] args) {
        Node head = new Node(1,
                     new Node(2,
                     new Node(3,
                     new Node(4,
                     new Node(5,
                     new Node(6, null))))));

        Node evenHead = new Node(-1, null); 
        Node oddHead = new Node(-1, null);   

        Node evenTail = evenHead;
        Node oddTail = oddHead;

        Node slow = head;
        int ind = 1;

        while (slow != null) {
            if (ind % 2 == 0) {
                evenTail.next = slow;
                evenTail = evenTail.next ;
            } else {
                oddTail.next = slow;
                oddTail =  oddTail.next;
            }
            slow = slow.next;
            ind++;
        }

       
        oddTail.next = null;
        evenTail.next = oddHead.next;

       
        Node temp = evenHead.next;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}

