class Solution {
    public int uniquePaths(int m, int n) {
     int[][]dp = new int[m][n]; //TABULATION
     for(int i=0; i<m; i++){
        for(int j=0; j<n; j++){
            if(i==0 || j==0) dp[i][j] = 1;
            else dp[i][j] = dp[i-1][j]+dp[i][j-1];
        }
     }
     return dp[m-1][n-1];
    }
}

    // static int[][] dp;  //memoization
    // public int uniquePaths(int m, int n) {
    //     dp = new int[m][n];  //rows 0 to m , cols 0 to n
    //     return path(m,n);
    // }
    // public int path(int m, int n){
    //     if(m==1 || n==1) return 1;
    //     if(dp[m-1][n-1]!=0) return dp[m-1][n-1];
    //     return dp[m-1][n-1] = path(m-1,n)+path(m,n-1);
    // }
//}