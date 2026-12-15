class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        // code here
        int n=adj.size();
        int[] dist=new int[n];
        Arrays.fill(dist,-1);
        Queue<Integer> q=new LinkedList<>();
        q.add(0);
        dist[0]=0;
        while(!q.isEmpty()){
            int u=q.poll();
            if(u==x)
            return dist[u];
            for(int v: adj.get(u)){
                if(dist[v]==-1){
                    dist[v]=dist[u]+1;
                    q.add(v);
                }
            }
        }
        return -1;
    }
}