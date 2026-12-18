class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                           int src, int dest) {
        // code here
      int V=adj.size();
      long INF=Long.MAX_VALUE/2;
      long[] dist=new long[V+1];
      Arrays.fill(dist,INF);
      PriorityQueue<long[]> pq=new PriorityQueue<>((a,b) ->Long.compare(a[0],b[0]));
      dist[dest]=0;
      pq.add(new long[]{0,dest});
      while(!pq.isEmpty()){
          long[] top=pq.poll();
          long d=top[0];
          int u=(int) top[1];
          if(d>dist[u]) continue;
          for(ArrayList<Integer> e: adj.get(u-1)){
              int v=e.get(0), w=e.get(1);
              if(dist[u]+w<dist[v]){
                  dist[v]=dist[u]+w;
                  pq.add(new long[]{dist[v],v});
              }
          }
      }
      ArrayList<Integer> path=new ArrayList<>();
      if(dist[src]==INF){
          path.add(-1);
          return path;
      }
      int cur=src;
      path.add(cur);
      while(cur!=dest){
          int best=-1;
          for(ArrayList<Integer> e: adj.get(cur-1)){
              int v=e.get(0), w=e.get(1);
              if(dist[v]+w==dist[cur] && (best==-1 || v<best)){
                  best=v;
              }
          }
          cur=best;
          path.add(cur);
      }
      return path;
        }
    }