class Solution {
    public int minFallingPathSum(int[][] matrix) {
        
        int n = matrix.length;
        int[][] dp = new int[n+1][n+1];


        // for(int ar[]:dp){
        //     Arrays.fill(ar,Integer.MAX_VALUE/2);
        // }

       int minima = Integer.MAX_VALUE;

        // for(int i=0;i<n;i++){
        //     min = Math.min(min,FindMinValue(dp,0,i,matrix));
        // }

        for(int i=0;i<n;i++){
            dp[n-1][i] = matrix[n-1][i];
        }

        for(int i=n-1;i>=0;i--){
              
            for(int j=0;j<n;j++){
                 int down = matrix[i][j]+dp[i+1][j];
                  
                 int RightDiag = matrix[i][j];
                 if(j+1<n ){
                    RightDiag += dp[i+1][j+1];
                 }else{
                    RightDiag+=Integer.MAX_VALUE/2;
                 }
                 int LeftDiag = matrix[i][j];
                 if(j-1>=0){
                    LeftDiag+=dp[i+1][j-1];
                 }else{
                    LeftDiag+=Integer.MAX_VALUE/2;
                 }

                 dp[i][j] = Math.min(down,Math.min(RightDiag,LeftDiag));
            }
        }

        for(int i=0;i<n;i++){
            minima = Math.min(minima,dp[0][i]);
        }

        return minima;
    }

    // public static int FindMinValue(int[][]dp,int row,int col,int[][]matrix){
        
    //     if(row<0 || col<0 || col>=matrix.length){
    //         return Integer.MAX_VALUE/2;
    //     }
        
    //     if(row==matrix.length-1){
    //         return matrix[row][col];
    //     }

    //     if(dp[row][col]!=Integer.MAX_VALUE) return dp[row][col];

        

    //      int down = matrix[row][col]+FindMinValue(dp,row+1,col,matrix);
    //      int RightDiag = matrix[row][col]+FindMinValue(dp,row+1,col+1,matrix);
    //      int LeftDiag = matrix[row][col]+FindMinValue(dp,row+1,col-1,matrix);


    //     return dp[row][col]=Math.min(down,Math.min(RightDiag,LeftDiag));
    // }
}