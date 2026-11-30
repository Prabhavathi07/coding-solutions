class Solution {
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        // code here
        int MOD=1000000007;
        int n=adj.size();
        int[] indegree=new int[n];
        long[] dp=new long[n];
        for(int i=0;i<n;i++){
            for(int node: adj.get(i)){
                indegree[node]++;
            }
        }
        dp[u]=1;
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int curr=q.poll();
            for(int node : adj.get(curr)){
                dp[node]=(dp[node]+dp[curr])%MOD;
                indegree[node]--;
                if(indegree[node]==0){
                    q.add(node);
                }
            }
        }
        return (int) dp[v];
        
    }
}