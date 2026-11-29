class Solution {
     private int[] parent;
    private int[] size;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        size = new int[n];

       
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

           
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            
            for (int[] restriction : restrictions) {

                int rootX = find(restriction[0]);
                int rootY = find(restriction[1]);

                if ((rootU == rootX && rootV == rootY) ||
                    (rootU == rootY && rootV == rootX)) {

                    valid = false;
                    break;
                }
            }

          
            if (valid) {
                union(u, v);
            }

            result[i] = valid;
        }

        return result;
    }
    private int find(int node) {

        if (parent[node] == node) {
            return node;
        }

        return parent[node] = find(parent[node]);
    }

   
    private void union(int u, int v) {

        int rootU = find(u);
        int rootV = find(v);

        if (rootU == rootV) {
            return;
        }

        if (size[rootU] < size[rootV]) {

            parent[rootU] = rootV;
            size[rootV] += size[rootU];

        } else {

            parent[rootV] = rootU;
            size[rootU] += size[rootV];
        }
    }
}