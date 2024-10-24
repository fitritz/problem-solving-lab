public class day_131_First_uppercase_index {

    public static void main(String[] args) {
        String text = "javaIsFun";
        System.out.println(firstUppercaseIndex(text, 0));
    }

    private static int firstUppercaseIndex(String text, int index) {
        if (index == text.length()) {
            return -1;
        }
        if (Character.isUpperCase(text.charAt(index))) {
            return index;
        }
        return firstUppercaseIndex(text, index + 1);
    }
}
