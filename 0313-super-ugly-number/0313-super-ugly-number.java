class Solution {

    // public class Pair implements Comparable<Pair>{
    //     int prime;
    //     int pointer;
    //     int value;
    //     Pair(int prime,int pointer,int value){
    //         this.prime = prime;
    //         this.pointer = pointer;
    //         this.value = value;
    //     }
    //     @Override
    //     public int compareTo(Pair p1){
    //         return this.value - p1.value;
    //     }
    // }


    public class Pair{
        int prime ;
        int pointer;
        int value;
        Pair(int prime,int pointer,int value){
            this.prime = prime;
            this.pointer = pointer;
            this.value = value;
        }
    }


    public int nthSuperUglyNumber(int n, int[] primes) {
        PriorityQueue<Pair> pq = new PriorityQueue<>( 
            (a,b) ->{
                return a.value - b.value;
            });

         int dp[] = new int[n+1];

         dp[1] = 1;

         for(int i=0;i<primes.length;i++){
                pq.add(new Pair(primes[i],1,primes[i]));
         }

         for(int i=2;i<=n;){

                Pair curr = pq.remove();

                if(dp[i-1]!=curr.value){
                        dp[i] = curr.value;
                        i++;
                } 

                pq.add(new Pair(curr.prime,curr.pointer+1,curr.prime*dp[curr.pointer+1]));
         }

         return dp[n];
    }
}