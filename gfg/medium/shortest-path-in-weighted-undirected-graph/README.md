# Shortest Path from Source to Destination

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected weighted graph with **V** vertices numbered from **1** to **V**, represented by an adjacency list **adj[][][]**, where adj[u] contains pairs [v, w] representing an undirected edge between vertices **u** and **v** with weight **w**.

You are also given two vertices **src** and **dest**. Find the shortest path from src to dest.

- If multiple shortest paths exist with the same total weight, return the one whose sequence of vertices is lexicographically smallest.
- If no path exists between src and dest, return {-1}.

 **Note:** The graph contains only positive-weighted edges, and the adjacency list follows 1-based indexing.

 **Examples:** 

```
Input: adj[][][] = [[[2, 2], [4, 1]], [[1, 2], [5, 5], [3, 4]], [[2, 4], [4, 3], [5, 1]], [[1, 1], [3, 3]], [[2, 5], [3, 1]]], src = 1, dest = 5
Output: [1, 4, 3, 5]
Explanation: The shortest path from vertex 1 to vertex 5 is 1 -> 4 -> 3 -> 5 with a total weight of 5.

``` ```
Input: adj[][][] = [[[2, 1], [3, 1]], [[1, 1], [4, 1], [5, 2]], [[1, 1], [4, 1]], [[2, 1], [3, 1], [6, 1]], [[2, 2], [6, 1]], [[4, 1], [5, 1]]], src = 1, dest = 6
Output: [1, 2, 4, 6]
Explanation: There are two shortest paths from 1 to 6 with total weight 3: 1 -> 2 -> 4 -> 6 and 1 -> 3 -> 4 -> 6. 
Since [1, 2, 4, 6] is lexicographically smaller, it is returned.

``` ```
Input: adj[][][] = [[[2, 4]], [[1, 4], [3, 2]], [[2, 2]], [[5, 1]], [[4, 1]]], src = 1, dest = 5
Output: [-1]
Explanation: Since there is no path between vertices 1 and 5, so return [-1].

```

## Solution

**Language:** Java  
**Runtime:** 0.5 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T17:45:54.172Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/shortest-path-in-weighted-undirected-graph/1)