public class day_197_Intersectio_two_lists {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Node common = new Node(8);
        common.next = new Node(10);

        Node headA = new Node(3);
        headA.next = new Node(7);
        headA.next.next = common;

        Node headB = new Node(99);
        headB.next = common;

        Node intersection = getIntersectionNode(headA, headB);
        System.out.println(intersection != null ? intersection.data : -1);
    }

    private static Node getIntersectionNode(Node a, Node b) {
        Node p1 = a;
        Node p2 = b;

        while (p1 != p2) {
            p1 = (p1 == null) ? b : p1.next;
            p2 = (p2 == null) ? a : p2.next;
        }

        return p1;
    }
}
