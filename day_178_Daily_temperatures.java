public class day_178_Daily_temperatures {

    public static void main(String[] args) {
        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};
        int[] answer = new int[temperatures.length];
        java.util.Stack<Integer> stack = new java.util.Stack<>();

        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int index = stack.pop();
                answer[index] = i - index;
            }
            stack.push(i);
        }

        for (int value : answer) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
