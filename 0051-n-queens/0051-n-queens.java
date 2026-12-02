class Solution {
    public List<List<String>> solveNQueens(int n) {
           char[][] board = new char[n][n];

        for (char[] row : board) {
            Arrays.fill(row, '.');
        }

        List<List<String>> result = new ArrayList<>();

        solve(board, 0, result);

        return result;
    }

      private void solve(char[][] board, int row,
                       List<List<String>> result){
        if(row == board.length){
            
              List<String> list = new ArrayList<>();

            for (char[] r : board) {
                list.add(new String(r));
            }

            result.add(list);

            return;

        }

        for(int col = 0;col<board.length;col++){
            if(isSafe(board,row,col)){
                board[row][col] = 'Q';

                solve(board, row + 1, result);

                
                board[row][col] = '.';
            }
           
        }
    }

     private boolean isSafe(char[][] board, int row, int col){
        for(int i = 0;i<row;i++){
            if(board[i][col] == 'Q'){
                return false;
            }
        }

        int maxLeft = Math.min(row,col);

        for(int i =1;i<=maxLeft;i++){
              if (board[row - i][col - i] == 'Q') {
                return false;
            }
        }

        int maxRight = Math.min(row,board.length-col-1);
        for(int i =1;i<=maxRight;i++){
            if (board[row - i][col + i] == 'Q') {
                return false;
            }
        }

        return true;
    }
}