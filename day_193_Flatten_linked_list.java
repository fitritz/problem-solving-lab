public class day_193_Flatten_linked_list {

    static class Node {
        int data;
        Node next;
        Node child;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.child = new Node(7);
        head.next.child.next = new Node(8);

        Node flat = flatten(head);
        printList(flat);
    }

    private static Node flatten(Node head) {
        if (head == null) {
            return null;
        }

        Node current = head;
        while (current != null) {
            if (current.child != null) {
                Node next = current.next;
                current.next = current.child;
                current.child = null;

                Node tail = current.next;
                while (tail.next != null) {
                    tail = tail.next;
                }
                tail.next = next;
            }
            current = current.next;
        }
        return head;
    }

    private static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}
