class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
            HashMap<Integer,Integer> hsmp = new HashMap<>();

            for(int i=0;i<nums.length;i++){
                hsmp.put(nums[i],i);
            }

            for(int arr[]:operations){

                int loc = hsmp.get(arr[0]);
                nums[loc] = arr[1];
                hsmp.put(arr[1],loc);
            }

            return nums;
    }
}