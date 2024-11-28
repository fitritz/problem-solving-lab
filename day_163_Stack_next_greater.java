public class day_163_Stack_next_greater {

    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 25};
        int[] result = new int[arr.length];
        java.util.Stack<Integer> stack = new java.util.Stack<>();

        for (int i = arr.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }
            result[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(arr[i]);
        }

        for (int value : result) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
