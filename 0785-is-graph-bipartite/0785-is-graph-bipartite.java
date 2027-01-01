class Solution {
   
    public boolean isBipartite(int[][] graph) {
       int n = graph.length;  
        int[] visited = new int[n];

        for(int node = 0;node < n;node++){
            {
                if(visited[node]==0 && !(bfs(graph , node , visited))){
                    return false;
                }
            }
        }

        return true;
    }

    private boolean bfs(int[][] graph , int node , int[] visited){
        visited[node] = 1;

        Queue<Integer> que = new LinkedList<>();

        que.offer(node);

        while(!que.isEmpty()){
            int current = que.poll();
            for(int neighbour : graph[current]){
                if(visited[neighbour] == 0){
                    visited[neighbour] = - visited[current];
                   que.offer(neighbour);
                }
                
                if(visited[neighbour] == visited[current]){
                    return false;
                }
                
            }
        }

        return true;
    }
}