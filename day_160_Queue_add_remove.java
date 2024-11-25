public class day_160_Queue_add_remove {

    public static void main(String[] args) {
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        queue.offer(11);
        queue.offer(22);
        queue.offer(33);

        int removed = queue.remove();
        System.out.println(removed);
        System.out.println(queue.peek());
    }
}
