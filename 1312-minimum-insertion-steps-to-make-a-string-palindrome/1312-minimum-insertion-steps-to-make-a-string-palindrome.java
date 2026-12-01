class Solution {
    public int minInsertions(String s) {
        String t = new StringBuilder(s).reverse().toString();

        return s.length() - lps(s, t);
    }

    private int lps(String s , String t){
        int n = s.length();
        int[] prev = new int[n+1];

        for(int i = 0;i<=n;i++){
            prev[i] = 0;
        }

        

        for(int i =1;i<=n;i++){

            int[] curr = new int[n+1];
            for(int j = 1;j<=n;j++){
                if(s.charAt(i-1) == t.charAt(j-1)){
                    curr[j] = 1 + prev[j-1];

                }
                else{
                    curr[j] = Math.max(prev[j] , curr[j-1]);
                }
            }

            prev = curr;
        }

        return prev[n];
    }
}