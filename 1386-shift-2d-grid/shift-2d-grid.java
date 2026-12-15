
import java.util.*;

class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {

        int m = grid.length;
        int n = grid[0].length;

        int total = m * n;

        k = k % total;

        int[][] result = new int[m][n];

        for (int row = 0; row < m; row++) {

            for (int col = 0; col < n; col++) {

                int oldPosition = row * n + col;

                int newPosition = (oldPosition + k) % total;

                int newRow = newPosition / n;
                int newCol = newPosition % n;

                result[newRow][newCol] = grid[row][col];
            }
        }

        List<List<Integer>> answer = new ArrayList<>();

        for (int row = 0; row < m; row++) {

            List<Integer> currentRow = new ArrayList<>();

            for (int col = 0; col < n; col++) {
                currentRow.add(result[row][col]);
            }

            answer.add(currentRow);
        }

        return answer;
    }
}
