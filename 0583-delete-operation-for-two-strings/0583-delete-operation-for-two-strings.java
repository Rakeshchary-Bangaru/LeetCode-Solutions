class Solution {
    public int minDistance(String word1, String word2) {
        int common = lcs(word1,word2);
        int deletions1 = word1.length() - common;

        int deletions2 = word2.length() -common;

        return deletions1 + deletions2 ;
    }

    private int lcs(String word1 , String word2){
        int n = word1.length();
        int m = word2.length();

        int[] prev = new int[m+1];

        for(int i =1;i<=n;i++){
            int[] curr = new int[m+1];

            for(int j = 1;j<=m;j++){

                if(word1.charAt(i-1) == word2.charAt(j-1) ){
                    curr[j] = 1 + prev[j-1];
                }
                else{
                    curr[j] = Math.max(prev[j] , curr[j-1]);
                }
            }

            prev = curr;
        }

        return prev[m];
    }
}