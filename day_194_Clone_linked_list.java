public class day_194_Clone_linked_list {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Node head = new Node(11);
        head.next = new Node(22);
        head.next.next = new Node(33);

        Node cloned = cloneList(head);
        printList(cloned);
    }

    private static Node cloneList(Node head) {
        if (head == null) {
            return null;
        }

        Node newHead = new Node(head.data);
        Node currentOld = head.next;
        Node currentNew = newHead;

        while (currentOld != null) {
            currentNew.next = new Node(currentOld.data);
            currentNew = currentNew.next;
            currentOld = currentOld.next;
        }

        return newHead;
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
