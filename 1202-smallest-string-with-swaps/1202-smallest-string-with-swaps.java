class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        
       int n = s.length();

       List<List<Integer>> Graph = new ArrayList<>();

       for(int i=0;i<n;i++){
        Graph.add(new ArrayList<>());
       }

       for(List<Integer> ls:pairs){

        int a = ls.get(0);
        int b = ls.get(1);

        Graph.get(a).add(b);
        Graph.get(b).add(a);
       }


       boolean [] visited = new boolean[n];
       
         char [] characters = s.toCharArray();

       for(int i=0;i<n;i++){

            if(visited[i]) continue;

            List<Integer> indices = new ArrayList<>();

            dfs(i,Graph,indices,visited);

            List<Character> chars = new ArrayList<>();

             for(int idx :indices){
                chars.add(characters[idx]);
             }

             Collections.sort(indices);
             Collections.sort(chars);

             for(int j=0;j<indices.size();j++){
                    characters[indices.get(j)] = chars.get(j);
             }

       }

       return new String(characters);
    }


    public void dfs(int node , List<List<Integer>> Graph,List<Integer> indices,boolean[]visited){

        visited[node] = true;

        indices.add(node);

        for(int neigh:Graph.get(node)){
             if(!visited[neigh]){
                dfs(neigh,Graph,indices,visited);
             }
        }

    }
}