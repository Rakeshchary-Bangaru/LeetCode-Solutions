class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int prev2 = 0;
        int prev1 = 1;
        int changed = 1;

        int maxLength = 1;

        for (int i = 1; i < n; i++) {

            int curr = 1;
            int currChanged = 2;

          
            if (nums[i] >= nums[i - 1]) {
                curr = prev1 + 1;

                currChanged = Math.max(currChanged,
                                       changed + 1);
            }

            
            if (i >= 2 && nums[i] >= nums[i - 2]) {
                currChanged = Math.max(currChanged,
                                       prev2 + 2);
            }

        
            maxLength = Math.max(maxLength, prev1 + 1);

            maxLength = Math.max(maxLength, currChanged);

            prev2 = prev1;
            prev1 = curr;
            changed = currChanged;
        }

        return maxLength;
    }
}