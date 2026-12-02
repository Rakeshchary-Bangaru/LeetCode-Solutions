import java.util.*;

class Solution {

    private int[] parent;
    private int[] size;

    public String smallestStringWithSwaps(
            String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];
        size = new int[n];

       
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        
        for (List<Integer> pair : pairs) {

            union(pair.get(0), pair.get(1));
        }

        
        HashMap<Integer, PriorityQueue<Character>> map =
                new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            map.computeIfAbsent(root,
                k -> new PriorityQueue<>())
                .offer(s.charAt(i));
        }

       
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            ans.append(map.get(root).poll());
        }

        return ans.toString();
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