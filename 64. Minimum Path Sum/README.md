# 64. Minimum Path Sum

### Difficulty: Medium

## Description
Given a m x n grid filled with non-negative numbers, find a path from top left to bottom right, which minimizes the sum of all numbers along its path.

Note: You can only move either down or right at any point in time.

 
Example 1:


Input: grid = [[1,3,1],[1,5,1],[4,2,1]]
Output: 7
Explanation: Because the path 1 → 3 → 1 → 1 → 1 minimizes the sum.


Example 2:


Input: grid = [[1,2,3],[4,5,6]]
Output: 12


 
Constraints:


	m == grid.length
	n == grid[i].length
	1 <= m, n <= 200
	0 <= grid[i][j] <= 200

## Submission Details
- **Status**: Accepted
- **Runtime**: 1
- **Memory**: 49732000
- **Language**: java

## Code
```java
class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int dp[][] = new int[m + 1][n + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return helper(m-1,n-1,dp,grid);
    }
    private int helper(int i,int j,int[][] dp,int[][] grid){
        if(i<0||j<0) return Integer.MAX_VALUE;
        if(i==0&&j==0) return grid[0][0];
        if(dp[i][j]!=-1)return dp[i][j];

        int top= helper(i-1,j,dp,grid);
        int left= helper(i,j-1,dp,grid);

        return dp[i][j]= grid[i][j]+Math.min(top,left);
    }
}
```
