class Solution {
    public int countPyramids(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        int[][] dp = new int[r][c];

        return upPyramids(dp, grid, r, c) + downPyramids(dp, grid, r, c);
    }

    public int upPyramids(int[][] dp, int[][] grid, int r, int c) {
        int ans = 0;
        for (int i = r - 1; i >= 0; i--) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 0) {
                    dp[i][j] = 0;
                } else {
                    dp[i][j] = 1;
                    if (i != r - 1 && j != c - 1 && j != 0) {
                        dp[i][j] = 1 + Math.min(dp[i + 1][j - 1], Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                        ans += dp[i][j] - 1;
                    }
                }
            }
        }
        return ans;
    }

    public int downPyramids(int[][] dp, int[][] grid, int r, int c) {
        int ans = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 0) {
                    dp[i][j] = 0;
                } else {
                    dp[i][j] = 1;
                    if (i != 0 && j != 0 && j != c - 1) {
                        dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i - 1][j + 1]));
                        ans += dp[i][j] - 1;
                    }
                }
            }
        }
        return ans;
    }
}
