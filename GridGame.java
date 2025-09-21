import java.util.*;

public class GridGame {

    static class Cell {
        int x, y, steps;

        Cell(int x, int y, int steps) {
            this.x = x;
            this.y = y;
            this.steps = steps;
        }
    }

    public static int minMoves(int[][] grid, int[] source, int[] destination, int[] moveRule) {
        int M = grid.length;
        int N = grid[0].length;
        boolean[][] visited = new boolean[M][N];

        // Directions based on move rule
        int[][] directions = {
                { moveRule[0], moveRule[1] },      // forward
                { moveRule[1], -moveRule[0] },     // right (90° clockwise)
                { -moveRule[1], moveRule[0] },     // left (90° counterclockwise)
                { -moveRule[0], -moveRule[1] }     // backward (180°)
        };

        Queue<Cell> queue = new LinkedList<>();
        queue.add(new Cell(source[0], source[1], 0));
        visited[source[0]][source[1]] = true;

        while (!queue.isEmpty()) {
            Cell current = queue.poll();

            if (current.x == destination[0] && current.y == destination[1]) {
                return current.steps;
            }

            for (int[] dir : directions) {
                int newX = current.x + dir[0];
                int newY = current.y + dir[1];

                if (isValid(newX, newY, M, N, grid, visited)) {
                    visited[newX][newY] = true;
                    queue.add(new Cell(newX, newY, current.steps + 1));
                }
            }
        }

        return -1; // destination not reachable
    }

    private static boolean isValid(int x, int y, int M, int N, int[][] grid, boolean[][] visited) {
        return x >= 0 && y >= 0 && x < M && y < N && grid[x][y] == 0 && !visited[x][y];
    }

    // Example usage
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int M = sc.nextInt();
        int N = sc.nextInt();
        int[][] grid = new int[M][N];
        for (int i = 0; i < M; i++)
            for (int j = 0; j < N; j++)
                grid[i][j] = sc.nextInt();

        int[] source = { sc.nextInt(), sc.nextInt() };
        int[] destination = { sc.nextInt(), sc.nextInt() };
        int[] moveRule = { sc.nextInt(), sc.nextInt() };

        int result = minMoves(grid, source, destination, moveRule);
        System.out.println(result);
    }
}
