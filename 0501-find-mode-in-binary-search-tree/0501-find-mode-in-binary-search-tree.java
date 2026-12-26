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
    int maxFreq = 0;
    int modes = 0;
    int prev = 0;
    int freq = 0;
    int i = 0;
    int afterfreq = 0;
    public int[] findMode(TreeNode root) {
        inorder(root);
       return mode(root);
    }

    private void inorder(TreeNode root ){
        if(root == null){
            return;
        }
       
        inorder(root.left);
          
        if(root.val == prev){
          freq++;
        }
        else{
            freq = 1;
        }
        if(freq > maxFreq){
            modes = 1;
        }
        else if(freq == maxFreq){
            modes++;
        }
        
        maxFreq = Math.max(freq , maxFreq);

        prev = root.val;

        inorder(root.right);
    }

    private int[] mode(TreeNode root){
        int[] ans = new int[modes];
          prev = 0;
    afterfreq = 0;
    i = 0;
        helper(root , ans);

        return ans ;
    }

    private void helper(TreeNode root , int[] ans){
        if(root == null){
            return;
        }

        helper(root.left , ans);
   

        if(root.val == prev){
            afterfreq++;
        }
        else{
            afterfreq =1;
        }

        if(afterfreq == maxFreq){
            ans[i] = root.val;
            i++;
            modes--;
        }

        prev = root.val;
        if(modes == 0){
            return ;
        }

        helper(root.right , ans);
    }
}