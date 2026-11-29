class Solution {
    public List<String> letterCombinations(String digits) {
       if (digits.isEmpty()) {
            return new ArrayList<>();
        }
       
       return comb("",digits);


    }

    private List<String> comb(String p , String up){
            if(up.isEmpty()){
                List<String> list = new ArrayList<>();
                list.add(p);
                return list;
            }

            List<String> list = new ArrayList<>();
            int digit = up.charAt(0) - '0';
         int start = (digit - 2) * 3;

        if (digit > 7) {
            start++;
        }

        int end = start + 3;

        if (digit == 7 || digit == 9) {
            end++;
        }

        for (int i = start; i < end; i++) {

            char ch = (char) ('a' + i);

            list.addAll(comb(p + ch, up.substring(1)));
        }


            return list;
    }
}