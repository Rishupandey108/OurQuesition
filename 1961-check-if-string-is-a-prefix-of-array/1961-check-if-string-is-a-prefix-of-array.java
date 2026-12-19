class Solution {
    public boolean isPrefixString(String s, String[] words) {
       StringBuilder sb = new StringBuilder();
       for(String st:words){
           sb.append(st);
           if(sb.toString().length()>=s.length()){
            break;
           }
       }
       return sb.toString().equals(s);
    }
}