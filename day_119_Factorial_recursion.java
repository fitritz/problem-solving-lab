public class day_119_Factorial_recursion {

    public static void main(String[] args) {
        int n = 6;
        System.out.println(factorial(n));
    }

    private static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}
