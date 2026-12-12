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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();

        Queue<TreeNode> que = new LinkedList<>();

        if(root == null){
            return result;
        }

        que.offer(root);

        while(!que.isEmpty()){
            int levelSize = que.size();

            List<Integer> currentLevel = new ArrayList<>();

            for(int i =0;i<levelSize;i++){

                TreeNode current = que.poll();
                currentLevel.add(current.val);

                if(current.left != null){
                    que.offer(current.left);
                }
                if(current.right != null){
                    que.offer(current.right);
                }
            }

            result.add(currentLevel);
        }

        Collections.reverse(result);
        return result;
    }
}