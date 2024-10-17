public class day_125_String_palindrome_recursion {

    public static void main(String[] args) {
        String text = "racecar";
        System.out.println(isPalindrome(text, 0, text.length() - 1));
    }

    private static boolean isPalindrome(String text, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (text.charAt(left) != text.charAt(right)) {
            return false;
        }
        return isPalindrome(text, left + 1, right - 1);
    }
}
