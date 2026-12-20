class Solution {
    public long subArrayRanges(int[] nums) {

        return sumMaximums(nums) - sumMinimums(nums);
    }

    private long sumMinimums(int[] nums) {
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();

        long sum = 0;

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || nums[stack.peek()] >= nums[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();

                int right = i;

                sum += 1L * nums[mid] *
                       (mid - left) * (right - mid);
            }

            if (i < n) {
                stack.push(i);
            }
        }

        return sum;
    }

    private long sumMaximums(int[] nums) {
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();

        long sum = 0;

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || nums[stack.peek()] <= nums[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();

                int right = i;

                sum += 1L * nums[mid] *
                       (mid - left) * (right - mid);
            }

            if (i < n) {
                stack.push(i);
            }
        }

        return sum;
    }
}