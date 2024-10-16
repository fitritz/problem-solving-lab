public class day_124_Binary_search_recursion {

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10, 12};
        int target = 10;
        System.out.println(binarySearch(arr, target, 0, arr.length - 1));
    }

    private static int binarySearch(int[] arr, int target, int left, int right) {
        if (left > right) {
            return -1;
        }
        int mid = left + (right - left) / 2;
        if (arr[mid] == target) {
            return mid;
        }
        if (arr[mid] < target) {
            return binarySearch(arr, target, mid + 1, right);
        }
        return binarySearch(arr, target, left, mid - 1);
    }
}
