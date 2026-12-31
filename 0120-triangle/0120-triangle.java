class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        
        int n = triangle.size();

        int[][] dp = new int[n][n];

        for(int ar[]:dp){
            Arrays.fill(ar,Integer.MAX_VALUE);
        }

        return FindTotal(n,triangle,0,0,dp);
    }

    public static int FindTotal(int n,List<List<Integer>> tri , int i,int j,int[][]dp){

        if(i==n-1) return tri.get(i).get(j);

        if(dp[i][j]!=Integer.MAX_VALUE) return dp[i][j];

        int e = tri.get(i).get(j)+FindTotal(n,tri,i+1,j,dp);
        int ed = tri.get(i).get(j)+FindTotal(n,tri,i+1,j+1,dp);

        return dp[i][j] = Math.min(e,ed);
    }
}