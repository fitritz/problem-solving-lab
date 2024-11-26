public class day_161_Stack_palindrome {

    public static void main(String[] args) {
        String text = "madam";
        java.util.Stack<Character> stack = new java.util.Stack<>();

        for (char c : text.toCharArray()) {
            stack.push(c);
        }

        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        System.out.println(text.equals(reversed.toString()));
    }
}
