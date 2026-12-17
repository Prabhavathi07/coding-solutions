class Solution {
    public boolean isTree(int V, int[][] edges) {
        // code here
        if(edges.length!=V-1){
            return false;
        }
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] e: edges){
            int u=e[0];
            int v=e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited=new boolean[V];
        dfs(0,adj,visited);
        for(int i=0;i<V;i++){
            if(!visited[i]){
                return false;
            }
        }
        return true;
    }
    void dfs(int node,ArrayList<ArrayList<Integer>> adj,boolean[] visited){
        visited[node]=true;
        for(int neighbour : adj.get(node)){
            if(!visited[neighbour]){
                dfs(neighbour,adj,visited);
            }
        }
    }
}