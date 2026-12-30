/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    List<Integer> sorted = new ArrayList<>();
    public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
        List<List<Integer>> ans = new ArrayList<>();
        
        helper(root);

        for(int i : queries){
             ans.add(binarySearch(i));
        }

        return ans;
    }

    private void helper(TreeNode root){
        if(root == null){
            return;
        }

        helper(root.left);

        sorted.add(root.val);

        helper(root.right);
    }

    private List<Integer>  binarySearch(int num){
        int start = 0;
        int end = sorted.size();
        List<Integer> list = new ArrayList<>();
       int floor = -1;
       int ceil = -1;

        while(start < end){
        int mid = start + (end - start)/2 ;
            if(num ==  sorted.get(mid)){
                 floor =  sorted.get(mid);
                 ceil =  sorted.get(mid);
                 list.add(floor);
                  list.add(ceil);

                  return list;
     
            }

            else if(num <  sorted.get(mid)){
                ceil =  sorted.get(mid);
                end = mid;
            }
            else{
                floor =  sorted.get(mid);
                start = mid+1;
            }
        }

        list.add(floor);
        list.add(ceil);

        return list;
    }
}