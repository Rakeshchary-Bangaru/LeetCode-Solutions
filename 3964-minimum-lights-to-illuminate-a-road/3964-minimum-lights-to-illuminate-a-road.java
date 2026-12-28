class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];
        boolean[] bulbs = new boolean[n];

      
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int min = Math.max(0, i - lights[i]);
                int max = Math.min(n - 1, i + lights[i]);

                diff[min]++;
                diff[max + 1]--;
            }
        }

      
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += diff[i];

            bulbs[i] = sum > 0;
        }

        
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!bulbs[i]) {
                count++;
                i += 2;
            }
        }

        return count;
    }
}