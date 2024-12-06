public class day_170_Valid_parentheses_sequence {

    public static void main(String[] args) {
        String sequence = "(()())";
        int balance = 0;

        for (char ch : sequence.toCharArray()) {
            if (ch == '(') {
                balance++;
            } else {
                balance--;
                if (balance < 0) {
                    System.out.println(false);
                    return;
                }
            }
        }

        System.out.println(balance == 0);
    }
}
