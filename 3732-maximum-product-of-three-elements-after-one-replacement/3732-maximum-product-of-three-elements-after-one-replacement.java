class Solution {
    public long maxProduct(int[] nums) {
           int first = 0;
           int second = 0;
           
           for(int n : nums){
                int abs = Math.abs(n);

                if(abs >= first){
                    second = first;
                    first = abs;

                }
                else if(abs > second){
                    second = abs;
                }
           }

           return 1L * first * second * 100000;
    }
}