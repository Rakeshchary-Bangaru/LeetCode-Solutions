class Solution {
    public int maxProfit(int[] prices) {
        int[][][] dp = new int[prices.length+1][2][3];
                    for (int[][] row : dp) {
                for (int[] col : row) {
                    Arrays.fill(col, -1);
                }
            }
        int buy = 1;
        int cap =2;
        return profits(prices,buy,cap,0,dp);
    }

    private int profits(int[] prices , int buy, int cap, int index , int[][][] dp){
        if(index == prices.length || cap == 0){
            return 0;
        }

        if(dp[index][buy][cap] != -1){
            return dp[index][buy][cap];
        }
        
        if(buy == 1){
            return dp[index][buy][cap] = Math.max(-prices[index]+ profits(prices,0,cap,index+1,dp) ,
                                                   0 + profits(prices,1,cap,index+1,dp));
        }

        return dp[index][buy][cap] = Math.max(prices[index]+ profits(prices,1,cap-1,index+1,dp) ,
                                                   0 + profits(prices,0,cap,index+1,dp));
    }
}