public class day_132_Last_occurrence_recursion {

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 3, 9, 3};
        int target = 3;
        System.out.println(lastOccurrence(arr, target, arr.length - 1));
    }

    private static int lastOccurrence(int[] arr, int target, int index) {
        if (index < 0) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return lastOccurrence(arr, target, index - 1);
    }
}
