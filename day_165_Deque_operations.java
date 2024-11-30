public class day_165_Deque_operations {

    public static void main(String[] args) {
        java.util.Deque<Integer> deque = new java.util.LinkedList<>();

        deque.addFirst(10);
        deque.addLast(20);
        deque.addFirst(5);

        System.out.println(deque.removeFirst());
        System.out.println(deque.removeLast());
        System.out.println(deque.peekFirst());
    }
}
