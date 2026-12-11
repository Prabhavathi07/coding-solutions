class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int n=adj.size();
        int[] d=new int[n];
        Queue<Integer> q=new LinkedList<>();
        boolean[] vis=new boolean[n];
        q.add(0);
        vis[0]=true;
        int far=0;
        while(!q.isEmpty()){
            int u=q.poll();
            far=u;
            for(int v:adj.get(u)){
                if(!vis[v]){
                    vis[v]=true;
                    d[v]=d[u]+1;
                    q.add(v);
                }
            }
        }
        Arrays.fill(d,0);
        Arrays.fill(vis,false);
        q.add(far);
        vis[far]=true;
        int ans=0;
        while(!q.isEmpty()){
            int u=q.poll();
            ans=Math.max(ans,d[u]);
            for(int v: adj.get(u)){
                if(!vis[v]){
                    vis[v]=true;
                    d[v]=d[u]+1;
                    q.add(v);
                }
            }
        }
        return ans;
    }
}