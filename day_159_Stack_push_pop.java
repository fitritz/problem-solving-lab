public class day_159_Stack_push_pop {

    public static void main(String[] args) {
        java.util.Stack<Integer> stack = new java.util.Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        int removed = stack.pop();
        System.out.println(removed);
        System.out.println(stack.peek());
    }
}
