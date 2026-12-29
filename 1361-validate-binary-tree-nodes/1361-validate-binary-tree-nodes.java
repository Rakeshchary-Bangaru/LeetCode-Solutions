class Solution {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        int[] indegree = new int[n];

        for(int i =0;i<n;i++){
                if(leftChild[i] != -1){
                indegree[leftChild[i]]++;
            }
            if(rightChild[i] != -1){
                indegree[rightChild[i]]++;
            }

        }

        for(int i =0;i<n;i++){
            if(indegree[i] > 1 ){
                return false;
            }
        }

        int root = -1;
        int rootCount = 0;
        for(int i =0;i<n;i++){
            if(indegree[i] == 0){
                rootCount++;

                root = i;
            }
        }

        if(rootCount != 1){
            return false;
        }

        int nodes = helper(leftChild , rightChild , root);

        return nodes == n;
    }

    private int helper(int[] leftChild , int[] rightChild , int i){
       if(i==-1){
        return 0;
       }

       int left =  helper(leftChild , rightChild , leftChild[i]);

      int right =   helper(leftChild , rightChild , rightChild[i]);

        return 1 + left + right;
    }
}