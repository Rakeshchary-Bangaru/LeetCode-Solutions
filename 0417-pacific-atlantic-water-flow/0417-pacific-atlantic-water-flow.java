class Solution {

    class Node {
        int i;
        int j;

        public Node(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }

    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, -1, 0, 1};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        List<List<Integer>> ans = new ArrayList<>();

        int n = heights.length;
        int m = heights[0].length;

        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];

        Queue<Node> pacificQue = new LinkedList<>();
        Queue<Node> atlanticQue = new LinkedList<>();

        for (int i = 0; i < n; i++) {

            pacific[i][0] = true;
            pacificQue.offer(new Node(i, 0));

            atlantic[i][m - 1] = true;
            atlanticQue.offer(new Node(i, m - 1));
        }

    
        for (int j = 0; j < m; j++) {

            if (!pacific[0][j]) {
                pacific[0][j] = true;
                pacificQue.offer(new Node(0, j));
            }

            if (!atlantic[n - 1][j]) {
                atlantic[n - 1][j] = true;
                atlanticQue.offer(new Node(n - 1, j));
            }
        }

      
        helper(heights, pacificQue, pacific);
        helper(heights, atlanticQue, atlantic);

        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (pacific[i][j] && atlantic[i][j]) {

                    List<Integer> list = new ArrayList<>();
                    list.add(i);
                    list.add(j);

                    ans.add(list);
                }
            }
        }

        return ans;
    }

    private void helper(int[][] heights,
                        Queue<Node> que,
                        boolean[][] visited) {

        int n = heights.length;
        int m = heights[0].length;

        while (!que.isEmpty()) {

            Node current = que.poll();

            for (int k = 0; k < 4; k++) {

                int nrow = current.i + dr[k];
                int ncol = current.j + dc[k];

                if (nrow >= 0 && nrow < n
                    && ncol >= 0 && ncol < m
                    && !visited[nrow][ncol]
                    && heights[nrow][ncol] >=
                       heights[current.i][current.j]) {

                    visited[nrow][ncol] = true;

                    que.offer(new Node(nrow, ncol));
                }
            }
        }
    }
}