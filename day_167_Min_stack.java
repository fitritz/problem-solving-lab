public class day_167_Min_stack {

    static class MinStack {
        private final java.util.Stack<Integer> stack = new java.util.Stack<>();
        private final java.util.Stack<Integer> minStack = new java.util.Stack<>();

        void push(int value) {
            stack.push(value);
            if (minStack.isEmpty() || value <= minStack.peek()) {
                minStack.push(value);
            }
        }

        int pop() {
            int removed = stack.pop();
            if (removed == minStack.peek()) {
                minStack.pop();
            }
            return removed;
        }

        int getMin() {
            return minStack.peek();
        }
    }

    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        minStack.push(5);
        minStack.push(2);
        minStack.push(7);
        System.out.println(minStack.getMin());
        minStack.pop();
        minStack.pop();
        System.out.println(minStack.getMin());
    }
}
