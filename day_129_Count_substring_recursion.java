public class day_129_Count_substring_recursion {

    public static void main(String[] args) {
        String text = "banana";
        String sub = "an";
        System.out.println(countSubstring(text, sub, 0));
    }

    private static int countSubstring(String text, String sub, int index) {
        if (index > text.length() - sub.length()) {
            return 0;
        }
        int current = text.startsWith(sub, index) ? 1 : 0;
        return current + countSubstring(text, sub, index + 1);
    }
}
