public class day_175_Priority_queue_max {

    public static void main(String[] args) {
        java.util.PriorityQueue<Integer> maxHeap =
                new java.util.PriorityQueue<>(java.util.Collections.reverseOrder());

        maxHeap.offer(30);
        maxHeap.offer(10);
        maxHeap.offer(20);

        System.out.println(maxHeap.poll());
        System.out.println(maxHeap.peek());
    }
}
