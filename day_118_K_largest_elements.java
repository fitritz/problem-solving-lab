public class day_118_K_largest_elements {

    public static void main(String[] args) {
        int[] arr = {7, 10, 4, 3, 20, 15};
        Integer[] boxed = java.util.Arrays.stream(arr).boxed().toArray(Integer[]::new);
        java.util.Arrays.sort(boxed, java.util.Collections.reverseOrder());
        for (int i = 0; i < 3; i++) {
            System.out.print(boxed[i] + " ");
        }
        System.out.println();
    }
}
