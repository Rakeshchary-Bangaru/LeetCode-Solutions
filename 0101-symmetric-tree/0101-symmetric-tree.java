class Solution {
    public boolean isSymmetric(TreeNode root) {

        if (root == null) {
            return true;
        }

        Deque<TreeNode> deq = new LinkedList<>();

        deq.addFirst(root.left);
        deq.addLast(root.right);

        while (!deq.isEmpty()) {

            TreeNode left = deq.removeFirst();
            TreeNode right = deq.removeLast();

            if (left == null && right == null) {
                continue;
            }

            if (left == null || right == null) {
                return false;
            }

            if (left.val != right.val) {
                return false;
            }

           
            if (left.right != null || right.left != null) {
                deq.addFirst(left.right);
                deq.addLast(right.left);
            }

            
            if (left.left != null || right.right != null) {
                deq.addFirst(left.left);
                deq.addLast(right.right);
            }
        }

        return true;
    }
}