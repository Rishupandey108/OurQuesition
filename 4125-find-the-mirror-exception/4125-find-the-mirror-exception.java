class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> hst = new HashSet<>();

        for(int a:nums){
            hst.add(a);
        }

        for(int a:nums){
            int num =0;

            int temp =a;
            while(temp>0){
                num = num*10+temp%10;
                temp/=10;
            }

            if(!hst.contains(num)){
                return a;
            }
            
        }

        return -1;
    }
}