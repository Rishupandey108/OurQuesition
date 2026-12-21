class Solution {
    public int integerReplacement(int n) {
         int count =0;

         long val = n;

         while(val>1){
            if(val%2==0){
                val/=2;
            }else{

               int max1 = integerReplacement((int)val+1);
               int max2 = integerReplacement((int)val-1);

               if(max1>max2){
                    val--;
               }else{
                val++;
               }
            }

            count+=1;
         }

         return count;
    }
}