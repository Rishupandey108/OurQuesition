class Solution {
    public int minimumDeleteSum(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();


        int dp[][] = new int[m+1][n+1];

        for(int arr[]:dp){
            Arrays.fill(arr,-1);
        }

        return MinimumDeletion(m,n,dp,0,0,s1,s2);
    }

    public static int MinimumDeletion(int m ,int n,int[][]dp,int i,int j,String s1,String s2){

        if(i>=m && j>=n){
            return 0;
        }


        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        
         if(i>=m){

             return dp[i][j] = s2.charAt(j) + MinimumDeletion(m,n,dp,i,j+1,s1,s2);

        }else if(j>=n){

            return dp[i][j] = s1.charAt(i) + MinimumDeletion(m,n,dp,i+1,j,s1,s2);

        }

        if(s1.charAt(i)==s2.charAt(j)){
            return MinimumDeletion(m,n,dp,i+1,j+1,s1,s2);
        }

        /// check for i left 
        int check_without_i = s1.charAt(i)+MinimumDeletion(m,n,dp,i+1,j,s1,s2);
         
         // check for j left 
         int check_without_j = s2.charAt(j)+MinimumDeletion(m,n,dp,i,j+1,s1,s2);

         return dp[i][j] = Math.min(check_without_i,check_without_j);
    }
}