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
    class Node{
        TreeNode root ;
        int counter;

        public Node(TreeNode root , int counter){
            this.root = root;
            this.counter = counter;
        }
    }
    int maxWidth = 0;
    public int widthOfBinaryTree(TreeNode root) {
        helper(root);

        return maxWidth;
    }

    private void helper(TreeNode root){
        Queue<Node> que = new LinkedList<>();
        int  parentIndex = 1;
        que.offer(new Node(root,parentIndex));

        int left = 0;
        int right = 0;
     
        while(!que.isEmpty()){
            int size = que.size();
             long baseIndex = (long)que.peek().counter;
            for(int i =0;i<size;i++){
                Node current = que.poll();
                 parentIndex = (int)((long)current.counter - baseIndex);
                if(i==0){
                    left = parentIndex;
;
                }
                if(i == size-1){
                    right = parentIndex;
                }

                if(current.root.left != null){
                    int leftIndex = 2 * parentIndex;
                    que.offer(new Node(current.root.left, leftIndex));
                }
                if(current.root.right != null){

                    int rightIndex = 2 * parentIndex+1;
                    que.offer(new Node(current.root.right,rightIndex));
                }
            }

            maxWidth = Math.max(maxWidth , right-left +1);
       

        }
    }
}