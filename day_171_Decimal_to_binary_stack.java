public class day_171_Decimal_to_binary_stack {

    public static void main(String[] args) {
        int number = 25;
        java.util.Stack<Integer> stack = new java.util.Stack<>();

        if (number == 0) {
            System.out.println(0);
            return;
        }

        while (number > 0) {
            stack.push(number % 2);
            number /= 2;
        }

        StringBuilder binary = new StringBuilder();
        while (!stack.isEmpty()) {
            binary.append(stack.pop());
        }

        System.out.println(binary);
    }
}
