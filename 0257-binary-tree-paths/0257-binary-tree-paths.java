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
    public List<String> binaryTreePaths(TreeNode root) {
       StringBuffer sb = new StringBuffer();
       List<String> result = new ArrayList<>();
       helper(root,result,sb);

       return result;
    }

    private void helper(TreeNode root , List<String> ans,StringBuffer sb){
       if(root == null){
        return;
       }
       int length = sb.length();
          sb.append(root.val);
          
        if(root.left == null && root.right == null){
        
            ans.add(sb.toString());
     
        }
        else{
            sb.append("->");
            helper(root.left,ans,sb);
            helper(root.right,ans,sb);
        }
        

        sb.setLength(length);
    }
}