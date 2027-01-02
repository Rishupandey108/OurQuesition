class Solution {
    public int minFallingPathSum(int[][] matrix) {
        
        int n = matrix.length;
        int[][] dp = new int[n][n];


        for(int ar[]:dp){
            Arrays.fill(ar,Integer.MAX_VALUE);
        }

        int min = Integer.MAX_VALUE;

        for(int i=0;i<n;i++){
            min = Math.min(min,FindMinValue(dp,0,i,matrix));
        }

        return min;
    }

    public static int FindMinValue(int[][]dp,int row,int col,int[][]matrix){
        
        if(row<0 || col<0 || col>=matrix.length){
            return Integer.MAX_VALUE/2;
        }
        
        if(row==matrix.length-1){
            return matrix[row][col];
        }

        if(dp[row][col]!=Integer.MAX_VALUE) return dp[row][col];

        

         int down = matrix[row][col]+FindMinValue(dp,row+1,col,matrix);
         int RightDiag = matrix[row][col]+FindMinValue(dp,row+1,col+1,matrix);
         int LeftDiag = matrix[row][col]+FindMinValue(dp,row+1,col-1,matrix);


        return dp[row][col]=Math.min(down,Math.min(RightDiag,LeftDiag));
    }
}