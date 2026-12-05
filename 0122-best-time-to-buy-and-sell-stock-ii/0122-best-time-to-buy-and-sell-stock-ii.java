class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;

        int[] ahead = new int[2];

        ahead[0] = 0;
        ahead[1] = 0;

        for(int i = n-1;i>=0;i--){
            int[] curr = new int[2];

            for(int buy = 0;buy<=1;buy++){
                long profit = 0;
                if(buy == 1){
                    profit = Math.max(-prices[i] + ahead[0], 0 + ahead[1]);
                }

                else{
                    profit = Math.max(prices[i]+ahead[1] , 0 + ahead[0]);
                }

                curr[buy] = (int)profit;
            }

            ahead = curr;
        }

        return ahead[1];
    }
}