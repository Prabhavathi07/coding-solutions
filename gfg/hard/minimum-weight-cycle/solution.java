class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int n=adj.size();
        int ans=Integer.MAX_VALUE;
        for(int u=0;u<n;u++){
            for(ArrayList<Integer> e: adj.get(u)){
                int v=e.get(0);
                int w=e.get(1);
                if(u<v){
                    e.set(1,Integer.MAX_VALUE);
                    for(ArrayList<Integer> rev: adj.get(v)){
                        if(rev.get(0)==u && rev.get(1)==w){
                            rev.set(1,Integer.MAX_VALUE);
                            break;
                        }
                    }
                    int[] dist=new int[n];
                    Arrays.fill(dist,Integer.MAX_VALUE);
                    dist[u]=0;
                    PriorityQueue<int[]> pq=new PriorityQueue<>((a,b) -> a[1]-b[1]);
                    pq.add(new int[]{u,0});
                    while(!pq.isEmpty()){
                        int[] cur=pq.poll();
                        int x=cur[0];
                        int d=cur[1];
                        if(d!=dist[x])
                        continue;
                        for(ArrayList<Integer> edge : adj.get(x)){
                            int y=edge.get(0);
                            int wt=edge.get(1);
                            if(wt!=Integer.MAX_VALUE && d+wt<dist[y]){
                                dist[y]=d+wt;
                                pq.add(new int[]{y,dist[y]});
                            }
                        }
                    }
                    if(dist[v]!=Integer.MAX_VALUE){
                        ans=Math.min(ans,dist[v]+w);
                    }
                    e.set(1,w);
                    for(ArrayList<Integer> rev: adj.get(v)){
                        if(rev.get(0)==u && rev.get(1)==Integer.MAX_VALUE){
                            rev.set(1,w);
                            break;
                        }
                    }
                }
            }
        }
        return ans;
    }
}