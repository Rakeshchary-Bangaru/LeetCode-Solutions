class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];
        int distinct = 0;

        for (int i = 0; i < s.length(); i++) {

            int index = s.charAt(i) - 'a';

            if (freq[index] == 0) {
                distinct++;
            }

            freq[index]++;
        }

        Arrays.sort(freq);

        int count = 0;

        for (int i = 0; i < 26 && distinct > k; i++) {

            if (freq[i] > 0) {
                count += freq[i];
                distinct--;
            }
        }

        return count;
    }
}