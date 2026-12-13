class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n=adj.size();
        int [] vis=new int[n];
        int [] pos=new int[n];
        Arrays.fill(pos,-1);
        int ans=-1,time=0;
        for(int i=0;i<n;i++){
            if(vis[i]!=0) continue;
            int u=i;
            int start=time;
            while(u!=-1 && vis[u]==0){
                vis[u]=1;
                pos[u]=time++;
                u=adj.get(u).isEmpty() ? -1:adj.get(u).get(0);
            }
            if(u!=-1 && vis[u]==1)
            ans=Math.max(ans,time-pos[u]);
            u=i;
            while(u!=-1 && vis[u]==1){
                vis[u]=2;
                u=adj.get(u).isEmpty() ?-1: adj.get(u).get(0);
            }
        }
        return ans;
    }
}