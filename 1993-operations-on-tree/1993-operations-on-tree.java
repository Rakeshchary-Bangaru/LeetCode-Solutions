class LockingTree {
    int[] lockedBy;
    int[] parent;
    List<List<Integer>> children;
  
    public LockingTree(int[] parent) {
        this.parent = parent;
        int n = parent.length;
        children = new ArrayList<>();
        lockedBy = new int[n];

       

        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }

        for (int i = 1; i < n; i++) {
            children.get(parent[i]).add(i);
        }
    }
    
    public boolean lock(int num, int user) {
        if(lockedBy[num] == 0){
            lockedBy[num] = user;
            return true;
        }

        return false;
    }
    
    public boolean unlock(int num, int user) {
        if(lockedBy[num] == user){
            lockedBy[num] = 0;
            return true;
        }

        return false;
    }
    
    public boolean upgrade(int num, int user) {
        
        if(lockedBy[num] != 0){
            return false;
        }

        int temp = num;
        while(parent[temp] != -1){
           
            if(lockedBy[parent[temp]] != 0){
                return false;
            }
            temp = parent[temp];
           
        }

     

        Queue<Integer> que = new LinkedList<>();

        que.offer(num);

        boolean lockedDesc = false;

        while(!que.isEmpty()){
            
                int current = que.poll();

                if(lockedBy[current] != 0){
                   lockedDesc = true;
                    lockedBy[current] = 0;
               
                }

                for(int j : children.get(current)){
                    que.offer(j);
                }
            
        }

        if(!lockedDesc){
            return false;
        }

       lockedBy[num] = user;

        return true;


    }
}

/**
 * Your LockingTree object will be instantiated and called as such:
 * LockingTree obj = new LockingTree(parent);
 * boolean param_1 = obj.lock(num,user);
 * boolean param_2 = obj.unlock(num,user);
 * boolean param_3 = obj.upgrade(num,user);
 */