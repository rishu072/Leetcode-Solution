class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid) + count(reverse(grid));
    }

    private int[][] reverse(int[][] grid) {
        int m = grid.length;
        int[][] reversed = new int[m][];

        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i];
        }

        return reversed;
    }

    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[] prev = new int[n];
        int[] curr = new int[n];

        int ans = 0;

        for (int r = 0; r < m; r++) {
            curr[0] = grid[r][0];
            curr[n - 1] = grid[r][n - 1];

            for (int c = 1; c < n - 1; c++) {
                int above = Math.min(
                    prev[c],
                    Math.min(prev[c - 1], prev[c + 1])
                );

                curr[c] = grid[r][c] * (above + 1);
                ans += grid[r][c] * above;
            }

            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return ans;
    }
}
