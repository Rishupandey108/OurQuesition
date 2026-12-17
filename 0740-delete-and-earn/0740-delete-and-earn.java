class Solution {
    public int deleteAndEarn(int[] nums) {
       int maxNum =0;
       for(int tr : nums)
       {
        maxNum = Math.max(maxNum,tr);
       } 

       int[] arr = new int[maxNum+1];

       for(int i:nums)
       {
        arr[i] +=i;
       }
       for(int j=2;j<arr.length;j++)
       {
        arr[j] = Math.max(arr[j-2]+arr[j],arr[j-1]);
       }
       return arr[arr.length-1];
    }
}