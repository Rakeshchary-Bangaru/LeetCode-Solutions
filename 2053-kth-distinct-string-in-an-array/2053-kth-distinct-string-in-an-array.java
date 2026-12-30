class Solution {
    public String kthDistinct(String[] arr, int k) {
        String ans = "";
        HashMap<String,Integer> map = new HashMap<>();

        for(int i = 0;i<arr.length;i++){
            String s = arr[i];

            if(!map.containsKey(s)){
                map.put(s,1);
            }
            else{
                map.put(s,(map.get(s))+1);
            }
        }

        for(int i =0;i<arr.length;i++){
            String s = arr[i];
            if(map.get(s) == 1){
                k--;
            }

            if(k==0){
                ans = s;
                return ans;
            }
            
        }

        return ans;
    }
}