class Solution {

        int [][] directions = {{0,1},{0,-1},{1,0},{-1,0}};

    public int[][] updateMatrix(int[][] mat) {
        int  m = mat.length;
        int n = mat[0].length;

        int[][]result = new int[m][n];

        Queue<int[]> Q = new LinkedList<>();

        for(int arr[]:result){
            Arrays.fill(arr,-1);
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]==0){
                    result[i][j] = 0;
                    Q.add(new int[]{i,j});
                }
            }
        }

        while(!Q.isEmpty()){
                int[] temp = Q.remove();

                int i = temp[0];
                int j = temp[1];

                for(int ar[]:directions){

                    int new_i = i+ar[0];
                    int new_j = j+ar[1];

                    if(new_i<m && new_i>=0 && new_j<n && new_j>=0 && result[new_i][new_j]==-1){
                        result[new_i][new_j] = result[i][j]+1;
                        Q.add(new int[]{new_i,new_j});
                    }
                }
        }

        return result;
    }
}