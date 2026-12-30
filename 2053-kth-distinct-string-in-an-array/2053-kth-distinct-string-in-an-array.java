class Solution {
    public String kthDistinct(String[] arr, int k) {
       HashMap<String,Integer> hsmp = new HashMap<>(); 
       for(String st:arr)hsmp.put(st,hsmp.getOrDefault(st,0)+1);

       for(String st : arr){
        if(hsmp.get(st)==1  && --k==0)
        {
         return st;
        }
       }
      
       return "";
    }
}