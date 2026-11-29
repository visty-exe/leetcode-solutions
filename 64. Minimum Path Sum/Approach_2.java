class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int dp[][] = new int[m + 1][n + 1];
        // for (int[] row : dp) {
        //     Arrays.fill(row, -1);
        // }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==0&&j==0){
                    dp[i][j]= grid[i][j];
                }
                else{
                    int up=i>0?dp[i-1][j]:Integer.MAX_VALUE;
                    int left=j>0?dp[i][j-1]:Integer.MAX_VALUE;
                    dp[i][j]= Math.min(up,left)+grid[i][j];
                }
            }
        }
        return dp[m-1][n-1];

        // return helper(m-1,n-1,dp,grid);
    }
    // private int helper(int i,int j,int[][] dp,int[][] grid){
    //     if(i<0||j<0) return Integer.MAX_VALUE;
    //     if(i==0&&j==0) return grid[0][0];
    //     if(dp[i][j]!=-1)return dp[i][j];

    //     int top= helper(i-1,j,dp,grid);
    //     int left= helper(i,j-1,dp,grid);

    //     return dp[i][j]= grid[i][j]+Math.min(top,left);
    // }
}