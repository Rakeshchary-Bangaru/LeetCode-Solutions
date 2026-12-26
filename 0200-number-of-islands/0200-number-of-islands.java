class Solution {

    class Node {
        int row ;
        int col;

        public Node(int row, int col){
            this.row = row;
            this.col = col;
        }
    }
    public int numIslands(char[][] grid) {
        int islands = 0;

        for(int i =0;i<grid.length;i++){
            for(int j = 0;j<grid[0].length;j++){

                if(grid[i][j] =='1'){
                    grid[i][j] = '0';
                    bfs(grid , i , j);
                    islands++;
                }
            }
        }

        return islands;
    }


    private void bfs(char[][] grid , int i , int j){

        Node node = new Node(i , j);

        Queue<Node> que = new LinkedList<>();

        que.offer(node);

        while(!que.isEmpty()){
            Node current = que.poll();

            int[] dr = {-1,0,1,0};

            int[] dc = {0,-1,0,1};

            for(int k =0;k<4;k++){

                int nrow = current.row + dr[k];

                int ncol = current.col + dc[k];

                if(nrow >= 0 && nrow < grid.length
                   && ncol >= 0 && ncol < grid[0].length
                   && grid[nrow][ncol] == '1'
                ){
                    que.offer(new Node(nrow,ncol));

                    grid[nrow][ncol] = '0';
                }
            }

        }

    }
}