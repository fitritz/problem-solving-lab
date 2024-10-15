public class day_123_Linear_search_recursion {

    public static void main(String[] args) {
        int[] arr = {7, 3, 9, 2, 8};
        int target = 2;
        System.out.println(linearSearch(arr, target, 0));
    }

    private static int linearSearch(int[] arr, int target, int index) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return linearSearch(arr, target, index + 1);
    }
}
