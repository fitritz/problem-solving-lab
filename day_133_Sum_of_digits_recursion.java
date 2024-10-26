public class day_133_Sum_of_digits_recursion {

    public static void main(String[] args) {
        int number = 9876;
        System.out.println(sumDigits(number));
    }

    private static int sumDigits(int number) {
        if (number == 0) {
            return 0;
        }
        return (number % 10) + sumDigits(number / 10);
    }
}
