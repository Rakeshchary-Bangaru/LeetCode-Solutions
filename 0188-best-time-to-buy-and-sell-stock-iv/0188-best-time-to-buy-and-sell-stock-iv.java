class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;

        int[][] after = new int[2][k+1];

        for(int i =n-1;i>=0;i--){
            int[][] curr = new int[2][k+1];

            for(int buy = 0;buy<=1;buy++){
                for(int j =1;j<=k;j++){
                    if(buy == 1){

                        curr[buy][j] = Math.max(-prices[i] + after[0][j] , after[1][j]);
                    }

                    else{
                        curr[buy][j] = Math.max(prices[i] + after[1][j-1] , after[0][j]);
                    }
                }
            }

            after = curr;
        }

        return after[1][k];
    }
}