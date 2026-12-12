class Solution {
    public long maxProduct(int[] nums) {
            Integer[] arr = new Integer[nums.length];

            for (int i = 0; i < nums.length; i++) {
                arr[i] = nums[i];
            }

         
            Arrays.sort(arr, (a, b) -> Integer.compare(
                Math.abs(a), Math.abs(b)
            ));

         
            for (int i = 0; i < nums.length; i++) {
                nums[i] = arr[i];
            }
        int n = nums.length;
        long product = 1;

        int last = nums[n-1];
        int prev = nums[n-2];

        product = (long)last * prev ;

        if(product < 0){
            return product * -100000 ;
        }

        else if(product > 0){
            return product * 100000;
        }
        else{
            return 0 ;
        }
    }
}