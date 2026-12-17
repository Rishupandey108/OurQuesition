class Solution {
    public int tribonacci(int n) {
        if(n==0) return 0;
       if(n==2) return 1;

       return tribo(n,0,0,1);

    }

    public int tribo(int n,int first , int second,int third){
        if(n==1){
            return third;
        }
        return tribo(n-1,second,third,(first+second+third));
    }
}