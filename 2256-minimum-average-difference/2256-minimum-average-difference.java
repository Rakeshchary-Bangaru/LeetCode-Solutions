class Solution {
    public int minimumAverageDifference(int[] nums) {
       int n = nums.length;
        long totalSum = 0;
        long prefixSum = 0;
        int index = -1;
        for(int num : nums){
            totalSum += num;
        }

        long diff = Long.MAX_VALUE;

        for(int i = 0;i<n;i++){
            prefixSum += nums[i];

            long suffixSum = totalSum - prefixSum;

            long leftAvg = prefixSum / (i+1) ;
            long rightAvg = 0;

            if(i != n-1){
                rightAvg = suffixSum / (n-i-1) ;
            }

            long absdiff = Math.abs(leftAvg-rightAvg);

            if(absdiff < diff){
                diff = absdiff;
                index = i;
            }
        }

        return index;

    }
}