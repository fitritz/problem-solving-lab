public class day_136_Hanoi_tower {

    public static void main(String[] args) {
        int disks = 3;
        solveHanoi(disks, 'A', 'C', 'B');
    }

    private static void solveHanoi(int n, char from, char to, char aux) {
        if (n == 0) {
            return;
        }
        solveHanoi(n - 1, from, aux, to);
        System.out.println(from + " -> " + to);
        solveHanoi(n - 1, aux, to, from);
    }
}
