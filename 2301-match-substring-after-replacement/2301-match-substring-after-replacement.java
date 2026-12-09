class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];

        for(char[]ar:mappings){

            map[ar[0]][ar[1]] = true;
        }

        for(int i=0;i<=s.length()-sub.length();i++){

            int j=0;

            while(j<sub.length()){

                if(sub.charAt(j)==s.charAt(i+j) || map[sub.charAt(j)][s.charAt(i+j)]){
                    j++;
                }else{
                    break;
                }
            }

            if(j==sub.length()){
                return true;
            }
        }

        return false;
    }
}