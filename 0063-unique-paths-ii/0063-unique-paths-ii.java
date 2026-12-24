class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        

        int[][]dp =new int[m][n];

        for(int a[]:dp){
            Arrays.fill(a,-1);
        }

        return UniquePaths(obstacleGrid,dp,m-1,n-1);
    }


    public static int UniquePaths(int[][]obstacleGrid,int[][]dp,int m,int n){

        if(m==0 && n==0 && obstacleGrid[m][n]!=1) return 1;
        if(m<0 || n<0 ) return 0;

        if(obstacleGrid[m][n]==1) return 0;

        if(dp[m][n]!=-1) return dp[m][n];

        int up = UniquePaths(obstacleGrid,dp,m-1,n);
        int left = UniquePaths(obstacleGrid,dp,m,n-1);

        return dp[m][n]=up+left;
    }
}