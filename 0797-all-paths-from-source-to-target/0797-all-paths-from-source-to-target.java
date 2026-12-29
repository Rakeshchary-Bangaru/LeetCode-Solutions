class Solution {

    List<List<Integer>> result;
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        result = new ArrayList<>();

        List<Integer> list = new ArrayList<>();

        helper( graph , list , 0 );

        return result;
    }

    private void helper(int[][] graph , List<Integer> list , int node  ){
       
       // Base Case
        if(node == graph.length - 1){
            list.add(node);
            result.add(new ArrayList<>(list));

            return;
        }
        list.add(node);
        for(int neighbour : graph[node]){
            
            helper(graph , list , neighbour);
          list.remove(list.size()-1);
          
            
        }
      
    }
}