class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        for(int ar[]:dp){
            Arrays.fill(ar,-1);
        }

        return FindMinPath(dp,grid,m-1,n-1);
    }

    public  int FindMinPath(int[][]dp,int[][]grid,int m,int n){

        if(m==0 && n==0){
            return grid[0][0];
        }

         if(m<0 || n<0){
            return Integer.MAX_VALUE;
        }

        if(dp[m][n]!=-1) return dp[m][n];

        int up =  FindMinPath(dp,grid,m-1,n);
        int left =  FindMinPath(dp,grid,m,n-1);
        

        return dp[m][n] = grid[m][n]+Math.min(left,up);
    }
}