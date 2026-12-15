class Solution {
    List<String> path = new ArrayList<>();

    public int sumNumbers(TreeNode root) {
        path.clear();
        StringBuffer sb = new StringBuffer();

        paths(root, sb);

        int sum = 0;

        for (int i = 0; i < path.size(); i++) {
            sum += Integer.parseInt(path.get(i));
        }

        return sum;
    }

    private void paths(TreeNode root, StringBuffer sb) {

        if (root == null) {
            return;
        }

        if (root.left == null && root.right == null) {
            sb.append(root.val);
            path.add(sb.toString());
            sb.deleteCharAt(sb.length() - 1);
            return;
        }

        sb.append(root.val);

        paths(root.left, sb);
        paths(root.right, sb);

        sb.deleteCharAt(sb.length() - 1);
    }
}