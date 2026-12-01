class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        
         
          long low = 1;
          long high=2*1000_000_000;


        // Calculate total Lcm  
        long L_ab = (long)a*b / GCD(a,b);
        long L_bc = (long)b*c / GCD(b,c);
        long L_ca = (long)c*a / GCD(c,a);
        long L_abc = (long)L_ab*c / GCD(L_ab,c);


        while(low<high){

             long mid = low + (high-low)/2;
            //  long calculation = Math.floorDiv(mid ,a)+Math.floorDiv(mid,b)+Math.floorDiv(mid,c) - Math.floorDiv(mid,L_ab) - Math.floorDiv(mid,L_bc) - Math.floorDiv(mid,L_ca) + Math.floorDiv(mid,L_abc);
            long calculation = mid/a + mid/b + mid/c - mid/L_ab - mid/L_bc - mid/L_ca + mid/L_abc;
             if(calculation>=n){
                high = mid;
             }else{
                low  = mid+1;
             }
        }

        return (int)low;
    }

    public static long GCD(long a,long b){
        return b==0?a:GCD(b,a%b);
    }

    
}