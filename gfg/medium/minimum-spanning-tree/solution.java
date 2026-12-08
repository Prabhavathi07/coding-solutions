class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int n=adj.size();
        boolean[] vi=new boolean[n];
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[1]-b[1]);
        pq.add(new int[]{0,0});
        int s=0;
        while(!pq.isEmpty()){
            int[] cur=pq.poll();
            int u=cur[0];
            int wt=cur[1];
            if(vi[u]) continue;
            vi[u]=true;
            s+=wt;
            for(ArrayList<Integer> edge:adj.get(u)){
                int v=edge.get(0);
                int w=edge.get(1);
                if(!vi[v]){
                    pq.add(new int[]{v,w});
                }
            }
        }
        return s;
    }
}