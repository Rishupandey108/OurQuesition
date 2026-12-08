class Solution {
    public int minimumAverageDifference(int[] nums) {
        
        int n  = nums.length;

        long prefix [] = new long[n];
        prefix[0] = nums[0];
        

        for(int i=1;i<n;i++){
            prefix[i] = prefix[i-1]+nums[i];
        }


        long smallsum =Long.MAX_VALUE;
        int index =0;



        for(int i=0;i<n;i++){

            long sum1 = (prefix[i]/(i+1));

            long sum2 =  i==n-1?0:(prefix[n-1] - prefix[i])/(n-1-i);

            long sum = Math.abs(sum1-sum2);

            if(sum<smallsum){
                smallsum = sum;
                index = i;
            } 
            
        }

        return (int)index;
    }
}