class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {

         int [] dp = new int[n+1];
         int[] pointer = new int[primes.length];        
         Arrays.fill(pointer,1);
         dp[1] = 1;

         for(int i=2;i<=n;i++){

            long min = Long.MAX_VALUE;

            for(int j=0;j<primes.length;j++){
                    min = Math.min(min,(long)primes[j]*dp[pointer[j]]);
            }

            dp[i] = (int)(min);

            for(int j=0;j<primes.length;j++){
                if((long)(primes[j]*dp[pointer[j]])==min){
                    pointer[j]++;
                }
            }
         }


       return dp[n];
    }
}