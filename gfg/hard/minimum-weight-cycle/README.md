# Minimum Weight Cycle

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an undirected and weighted graph represented by an adjacency list  **adj[][][]**, where adj[u] contains pairs [v, w] representing an edge between vertices  **u**  and  **v**  with weight  **w**.

Find the minimum weight cycle in the graph and return its total weight.

 **Note:** The graph is guaranteed to contain at least one cycle.

 **Examples:** 

```
Input: adj[][][] = [[[1, 2], [4, 3]], [[0, 2], [2, 2], [3, 1], [4, 1]], [[1, 2], [3, 4]], [[1, 1], [2, 4]], [[1, 1], [0, 3]]]

Output: 6
Explanation: 

Minimum-weighted cycle is  0 -> 1 -> 4 -> 0 with a total weight of 6(2 + 1 + 3).
```

```
Input: adj[][][] = [[[1, 3], [4, 1]], [[0, 3], [2, 2], [4, 2], [3, 1]], [[1, 2], [3, 3]], [[1, 1], [4, 2], [2, 3]], [[0, 1], [1, 2], [3, 2]]]

Output: 5
Explanation: 

Minimum-weighted cycle is  1 -> 3 -> 4 -> 1 with a total weight of 5(1 + 2 + 2).

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T17:24:27.528Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-weight-cycle/1)