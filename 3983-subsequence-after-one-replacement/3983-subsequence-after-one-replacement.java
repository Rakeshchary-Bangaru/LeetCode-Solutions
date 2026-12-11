class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int exact = n - 1;
        int replaced = n - 1;

        for (int j = m - 1; j >= 0; j--) {

            char curr = t.charAt(j);

            if (s.charAt(replaced) == curr) {
                replaced--;
            }

            replaced = Math.min(replaced, exact - 1);

            if (s.charAt(exact) == curr) {
                exact--;
            }

            if (replaced < 0) {
                return true;
            }
        }

        return false;
    }
}