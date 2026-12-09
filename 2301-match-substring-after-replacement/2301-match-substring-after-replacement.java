class Solution {
    public boolean matchReplacement(String s, String sub,
                                    char[][] mappings) {

        int n = s.length();
        int m = sub.length();

        boolean[][] allowed = new boolean[128][128];

        for (char[] mapping : mappings) {

            allowed[mapping[0]][mapping[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {

            boolean flag = true;

            for (int j = 0; j < m; j++) {

                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                if (original != target &&
                    !allowed[original][target]) {

                    flag = false;
                    break;
                }
            }

            if (flag) {
                return true;
            }
        }

        return false;
    }
}