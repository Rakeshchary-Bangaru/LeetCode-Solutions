import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

      
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }

        
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];


        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

             
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

           
                if (group[prev] != group[i]) {

                    groupGraph.get(group[prev]).add(group[i]);

                    groupIndegree[group[i]]++;
                }
            }
        }

    
        List<Integer> itemOrder =
                topoSort(itemGraph, itemIndegree);

        List<Integer> groupOrder =
                topoSort(groupGraph, groupIndegree);

        
        if (itemOrder.size() != n ||
            groupOrder.size() != m) {

            return new int[0];
        }

        
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {

            groupItems.get(group[item]).add(item);
        }

    
        int[] answer = new int[n];

        int index = 0;

        for (int g : groupOrder) {

            for (int item : groupItems.get(g)) {

                answer[index++] = item;
            }
        }

        return answer;
    }

    
    private List<Integer> topoSort(
            List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> queue = new ArrayDeque<>();

        List<Integer> order = new ArrayList<>();

    
        for (int i = 0; i < indegree.length; i++) {

            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();

            order.add(node);

            for (int neighbour : graph.get(node)) {

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {

                    queue.offer(neighbour);
                }
            }
        }

        return order;
    }
}