class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][n+1];
        for(int[] arr : dp){
             Arrays.fill(arr,-1);
        }
       
        return lis(nums,0,-1,dp,n);
    }

    private int lis(int[] nums , int index , int prev , int[][] dp , int n){
        if(index == n){
            return 0;
        }

        if(dp[index][prev+1] != -1){
            return dp[index][prev+1];
        }

        int len = 0 + lis(nums,index+1,prev,dp,n);

        if(prev == -1 || nums[index] > nums[prev]){

            len = Math.max(len, 1+lis(nums,index+1,index,dp,n));
        }

        return dp[index][prev+1] = len;
    }
}