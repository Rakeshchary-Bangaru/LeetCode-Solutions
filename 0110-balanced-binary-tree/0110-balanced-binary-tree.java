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
    public boolean isBalanced(TreeNode root) {
        int height = helper(root);

        return height != -1 ;
    }

    private int helper(TreeNode root){
        if(root == null){
            return 0;
        }

        int leftHeight = helper(root.left);

        if(leftHeight == -1){
            return -1;
        }

        int rightHeight = helper(root.right);

        if(rightHeight == -1){
            return -1;
        }

        if(Math.abs(leftHeight-rightHeight) > 1){
            return -1;
        }

        return 1 + Math.max(leftHeight , rightHeight);
    }
}