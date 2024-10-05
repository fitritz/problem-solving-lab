public class day_114_Interpolation_search {

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9};
        int target = 5;
        int index = java.util.Arrays.binarySearch(arr, target);
        System.out.println(index);
    }
}
