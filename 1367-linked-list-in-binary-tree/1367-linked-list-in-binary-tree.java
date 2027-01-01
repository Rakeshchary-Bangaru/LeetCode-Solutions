/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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
     
    public boolean isSubPath(ListNode head, TreeNode root) {
       boolean ans = false;
        
        return startingNode(root , head ,  ans); 
    }

    private boolean startingNode(TreeNode root , ListNode head , boolean ans){
   
        if(root == null){
            return false;
        }

        if(root.val == head.val){
          ListNode temp = head;
          ans =  helper(root , temp);
             
        }

        if(ans){
            return true;
        }
  

        return startingNode(root.left , head , ans) || startingNode(root.right , head ,ans);
      
    }

    private boolean helper(TreeNode root , ListNode temp){
      if (temp == null) return true;

      if (root == null) return false;

     if (root.val != temp.val) return false;
        if(root.val == temp.val && temp.next == null){
            return true;
        }
        if(root.val == temp.val){
            temp = temp.next;

        }

        return helper(root.left , temp) || helper(root.right , temp);


    }
}