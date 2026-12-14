class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dp = new int[m][n];
        int count = 0;
        for(int i = 0; i < dp.length; i++){
            for(int j = 0; j < dp[0].length; j++){
                dp[i][j] = -1;
            }
        }
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1){
                    count += dfs1(i, j, grid, dp) - 1;
                }
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = -1;
            }
        }

        // count += countInversePyramid(grid, dp);
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1){
                    count += dfs2(i, j, grid, dp) - 1;
                }
            }
        }

        return count;
    }

    // public int countInversePyramid(int[][] grid, int[][] dp){
    //     int count = 0;
    //     for(int i = 0; i < grid.length; i++){
    //         for(int j = 0; j < grid[0].length; j++){
    //             if(grid[i][j] == 1){
    //                 count += dfs2(i, j, grid, dp) - 1;
    //             }
    //         }
    //     }
    //     return count; 
    // }
    public int dfs1(int row, int col, int[][] grid, int[][] dp){
        if(row >= grid.length || col >= grid[0].length || col < 0 || grid[row][col] != 1) return 0;

        if(dp[row][col] != -1) return dp[row][col];

        int left = dfs1(row+1, col-1, grid, dp);
        int middle = dfs1(row+1, col, grid, dp);
        int right = dfs1(row+1, col+1, grid, dp);

        return dp[row][col] = 1 + Math.min(left, Math.min(middle, right));
    }
    public int dfs2(int row, int col, int[][] grid, int[][] dp){
        if(row < 0 || col >= grid[0].length || col < 0 || grid[row][col] != 1) return 0;

        if(dp[row][col] != -1) return dp[row][col];

        int left = dfs2(row-1, col-1, grid, dp);
        int middle = dfs2(row-1, col, grid, dp);
        int right = dfs2(row-1, col+1, grid, dp);

        return dp[row][col] = 1 + Math.min(left, Math.min(middle, right));
    }
}