class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {

        Map<TreeNode, List<TreeNode>> map = new HashMap<>();
        buildGraph(root, map);

        Queue<TreeNode> queue = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        queue.offer(target);
        visited.add(target);

        int distance = 0;

        while (!queue.isEmpty()) {

            if (distance == k) {
                break;
            }

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                TreeNode current = queue.poll();

                for (TreeNode neighbour : map.get(current)) {

                    if (!visited.contains(neighbour)) {
                        queue.offer(neighbour);
                        visited.add(neighbour);
                    }
                }
            }

            distance++;
        }

        List<Integer> ans = new ArrayList<>();

        while (!queue.isEmpty()) {
            ans.add(queue.poll().val);
        }

        return ans;
    }

    private void buildGraph(TreeNode root,
                            Map<TreeNode, List<TreeNode>> map) {

        if (root == null) {
            return;
        }

        map.putIfAbsent(root, new ArrayList<>());

        if (root.left != null) {

            map.putIfAbsent(root.left, new ArrayList<>());

            map.get(root).add(root.left);
            map.get(root.left).add(root);

            buildGraph(root.left, map);
        }

        if (root.right != null) {

            map.putIfAbsent(root.right, new ArrayList<>());

            map.get(root).add(root.right);
            map.get(root.right).add(root);

            buildGraph(root.right, map);
        }
    }
}