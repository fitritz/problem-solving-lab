public class day_173_Queue_using_stack {

    static class QueueWithStacks {
        private final java.util.Stack<Integer> in = new java.util.Stack<>();
        private final java.util.Stack<Integer> out = new java.util.Stack<>();

        void offer(int value) {
            in.push(value);
        }

        int poll() {
            moveIfNeeded();
            return out.pop();
        }

        private void moveIfNeeded() {
            if (out.isEmpty()) {
                while (!in.isEmpty()) {
                    out.push(in.pop());
                }
            }
        }
    }

    public static void main(String[] args) {
        QueueWithStacks queue = new QueueWithStacks();
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        System.out.println(queue.poll());
        System.out.println(queue.poll());
    }
}
