class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prerequisite = new int[n];

     
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisite[v] |= (1 << u);
        }

        int totalStates = 1 << n;

        int[] dp = new int[totalStates];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < totalStates; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {

                if ((mask & (1 << node)) != 0) {
                    continue;
                }

        
                if ((mask & prerequisite[node])
                        != prerequisite[node]) {
                    continue;
                }

                int newMask = mask | (1 << node);

                int profit = dp[mask] + score[node] * position;

                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        return dp[totalStates - 1];
    }
}