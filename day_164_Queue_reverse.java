public class day_164_Queue_reverse {

    public static void main(String[] args) {
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        queue.offer(4);

        java.util.Stack<Integer> stack = new java.util.Stack<>();
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }

        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }

        System.out.println(queue);
    }
}
