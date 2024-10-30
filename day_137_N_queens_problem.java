public class day_137_N_queens_problem {

    public static void main(String[] args) {
        int n = 4;
        int[] cols = new int[n];
        java.util.Arrays.fill(cols, -1);
        System.out.println(placeQueens(0, cols));
    }

    private static boolean placeQueens(int row, int[] cols) {
        if (row == cols.length) {
            printBoard(cols);
            return true;
        }

        for (int col = 0; col < cols.length; col++) {
            if (isSafe(row, col, cols)) {
                cols[row] = col;
                if (placeQueens(row + 1, cols)) {
                    return true;
                }
                cols[row] = -1;
            }
        }
        return false;
    }

    private static boolean isSafe(int row, int col, int[] cols) {
        for (int i = 0; i < row; i++) {
            int placedCol = cols[i];
            if (placedCol == col || Math.abs(placedCol - col) == Math.abs(i - row)) {
                return false;
            }
        }
        return true;
    }

    private static void printBoard(int[] cols) {
        for (int row = 0; row < cols.length; row++) {
            for (int col = 0; col < cols.length; col++) {
                System.out.print(cols[row] == col ? "Q " : ". ");
            }
            System.out.println();
        }
    }
}
