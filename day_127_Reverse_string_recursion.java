public class day_127_Reverse_string_recursion {

    public static void main(String[] args) {
        String text = "algorithm";
        System.out.println(reverse(text));
    }

    private static String reverse(String text) {
        if (text.isEmpty()) {
            return text;
        }
        return reverse(text.substring(1)) + text.charAt(0);
    }
}
