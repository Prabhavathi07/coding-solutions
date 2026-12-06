class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int n=adj.size();
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=0;i<n;i++)
        ans.add(new ArrayList<>());
        for(int i=0;i<n;i++){
            boolean[] vis=new boolean[n];
            dfs(i,i,adj,ans,vis);
        }
        return ans;
        }
        void dfs(int src,int u,ArrayList<ArrayList<Integer>> adj,ArrayList<ArrayList<Integer>> ans,boolean[] vis){
            vis[u]=true;
            for(int v: adj.get(u)){
                if(!vis[v]){
                    ans.get(v).add(src);
                    dfs(src,v,adj,ans,vis);
                }
            }
        }
        
    }