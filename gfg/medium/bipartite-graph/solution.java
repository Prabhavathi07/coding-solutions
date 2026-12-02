class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n=adj.size();
        int[] color=new int[n];
        java.util.Arrays.fill(color,-1);
        java.util.Queue<Integer> q=new java.util.LinkedList<>();
        for(int i=0;i<n;i++){
            if(color[i]==-1){
                q.add(i);
                color[i]=0;
                while(!q.isEmpty()){
                    int curr=q.poll();
                    for(int next :adj.get(curr)){
                        if(color[next]==-1){
                            color[next]=1-color[curr];
                            q.add(next);
                            
                        }
                        else if(color[next]==color[curr]){
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}