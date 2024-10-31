public class day_138_Rat_in_maze {

    public static void main(String[] args) {
        int[][] maze = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {0, 1, 0, 0},
            {1, 1, 1, 1}
        };
        boolean reachable = canReach(maze, 0, 0, new boolean[maze.length][maze[0].length]);
        System.out.println(reachable);
    }

    private static boolean canReach(int[][] maze, int row, int col, boolean[][] visited) {
        if (row < 0 || col < 0 || row >= maze.length || col >= maze[0].length) {
            return false;
        }
        if (maze[row][col] == 0 || visited[row][col]) {
            return false;
        }
        if (row == maze.length - 1 && col == maze[0].length - 1) {
            return true;
        }

        visited[row][col] = true;

        boolean found = canReach(maze, row + 1, col, visited)
            || canReach(maze, row - 1, col, visited)
            || canReach(maze, row, col + 1, visited)
            || canReach(maze, row, col - 1, visited);

        visited[row][col] = false;
        return found;
    }
}
