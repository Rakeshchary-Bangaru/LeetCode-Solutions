class Solution {
    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int count = 0;

        int[] prev = new int[n];

       
        for (int i = m - 1; i >= 0; i--) {

            int[] curr = new int[n];

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                curr[j] = 1;

                if (j > 0 && j < n - 1) {

                    curr[j] = 1 + Math.min(
                        prev[j - 1],
                        Math.min(prev[j], prev[j + 1])
                    );
                }

                count += curr[j] - 1;
            }

            prev = curr;
        }

   
        prev = new int[n];

        
        for (int i = 0; i < m; i++) {

            int[] curr = new int[n];

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    continue;
                }

                curr[j] = 1;

                if (j > 0 && j < n - 1) {

                    curr[j] = 1 + Math.min(
                        prev[j - 1],
                        Math.min(prev[j], prev[j + 1])
                    );
                }

                count += curr[j] - 1;
            }

            prev = curr;
        }

        return count;
    }
}