class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        Boolean[][][] dp = new Boolean[n + 1][m + 1][2001];
        return recursive(s1,s2,0,0,0,dp);
    }

    private boolean recursive(String s1 , String s2 , int i , int j, int diff, Boolean[][][] dp ){
        if(i == s1.length() && j == s2.length()){
            return diff == 0;
        }

        if(dp[i][j][diff + 1000] != null ) return dp[i][j][diff + 1000];

        if (diff == 0 &&
            i < s1.length() &&
            j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            return dp[i][j][diff + 1000] =  recursive(s1, s2, i + 1, j + 1, diff,dp);
        }

        if (diff <= 0) {
                int num = 0;

                for (int k = i; k < s1.length() &&
                    Character.isDigit(s1.charAt(k)); k++) {

                    num = num * 10 + (s1.charAt(k) - '0');

                    if (recursive(s1, s2, k + 1, j, diff + num,dp)) {
                        return dp[i][j][diff + 1000] = true;
                    }
                }
            }

            if(diff >=0){
                int num = 0;

                for(int k = j;k<s2.length() && Character.isDigit(s2.charAt(k));k++){
                    num = num*10 + (s2.charAt(k) - '0');

                    if(recursive(s1,s2,i,k+1,diff-num,dp)){
                        return dp[i][j][diff + 1000] = true;
                    }
                }
            }

        if (diff > 0 && j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            return dp[i][j][diff + 1000] = recursive(s1, s2, i, j + 1, diff - 1,dp);
        }

        if (diff < 0 && i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            return dp[i][j][diff + 1000] =  recursive(s1, s2, i + 1, j, diff + 1,dp);
        }
            return dp[i][j][diff + 1000] = false;
    }

}