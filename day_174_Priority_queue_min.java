public class day_174_Priority_queue_min {

    public static void main(String[] args) {
        java.util.PriorityQueue<Integer> minHeap = new java.util.PriorityQueue<>();
        minHeap.offer(30);
        minHeap.offer(10);
        minHeap.offer(20);

        System.out.println(minHeap.poll());
        System.out.println(minHeap.peek());
    }
}
