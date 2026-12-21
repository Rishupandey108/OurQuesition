class Solution {
    public int integerReplacement(int n) {
         int count =0;

         long val = n;

         while(val>1){
            if(val%2==0){
                val/=2;
            }else{

                if(val==3 ||val%4==1){
                    val-=1;
                }else{
                    val+=1;
                }
            }

            count+=1;
         }

         return count;
    }
}