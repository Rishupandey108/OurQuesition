class Solution {
    public int uniquePathsIII(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;
        int a =0,b=0,zeros=0;

        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                if(grid[i][j]==0)zeros++;
                if(grid[i][j]==1){
                    a=i;
                    b=j;
                }
            }
        }
        return uniquePath(grid,a,b,zeros);
    }

    
    public static int uniquePath(int[][]grid,int i,int j,int zeros){

        if(i>=grid.length || j>=grid[0].length || i<0 || j<0 || grid[i][j]==-1) return 0;


        if(grid[i][j]==2)return zeros==-1?1:0;

        grid[i][j] = -1;
        zeros--;
        int pathcount = uniquePath(grid,i+1,j,zeros)+uniquePath(grid,i,j+1,zeros)+uniquePath(grid,i-1,j,zeros)+uniquePath(grid,i,j-1,zeros);

        grid[i][j] = 0;
        zeros++;

        return pathcount;


    }
}