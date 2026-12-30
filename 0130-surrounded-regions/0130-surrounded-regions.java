class Solution {
    class Node{
        int i;
        int j;

        public Node(int i , int j){
            this.i = i;
            this.j = j;
        }
    }
    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;

        for(int i =0;i<m;i++){
            // First Row
            if(board[0][i] == 'O'){
                bfs(board , 0 ,i);
            }
            // Last Row
            if(board[n-1][i] == 'O'){
                bfs(board , n-1,i);
            }
        }

         for(int i =0;i<n;i++){
            // First Column
            if(board[i][0] == 'O'){
                bfs(board , i ,0);
            }
            // Last Column
            if(board[i][m-1] == 'O'){
                bfs(board,i,m-1);
            }
        }

        for(int i =0;i<n;i++){
            for(int j = 0;j<m;j++){

                if(board[i][j] == 'O'){
                    board[i][j] = 'X';
                }

                if(board[i][j] == '#'){
                    board[i][j] = 'O';
                }
            }
        }


    }

    private void bfs(char[][] board , int i , int j){
        int n = board.length;
        int m = board[0].length;
        Node node = new Node(i,j);
        Queue<Node> que = new LinkedList<>();

        que.offer(node);

        int[] dr = {-1,0,1,0};

        int[] dc = {0,-1,0,1};
         board[i][j] = '#';
        while(!que.isEmpty()){
            Node  newNode = que.poll();
            for(int k = 0;k<4;k++){
                int nrow = newNode.i + dr[k];
                int ncol = newNode.j + dc[k];

                if(nrow >=0 && nrow < n
                    && ncol >=0 && ncol < m
                    && board[nrow][ncol] == 'O'
                ){
                   board[nrow][ncol] = '#';

                   que.offer(new Node(nrow , ncol));
                }
            }
        }
    }
}