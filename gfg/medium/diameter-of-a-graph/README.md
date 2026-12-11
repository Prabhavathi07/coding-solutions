# Graph Diameter

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected connected graph with V vertices numbered from  **0**  to  **V - 1**, represented as an adjacency list  **adj[][]**, where adj[u] contains all vertices directly connected to vertex u.

Find the diameter of the graph. Diameter of a graph is the number of edges in the longest path between any two vertices in the graph.

 **Note:**  The graph does not contain any cycles.

 **Examples:** 

```
Input: adj[][] = [[1, 4], [0, 3, 2], [1, 5], [1], [0], [2]]
    
Output: 4
Explanation: The longest path in the graph is from vertices 4 to vertices 5 (4 -> 0 -> 1 -> 2 -> 5).

```

```
Input: adj[][] = [[2, 4, 3], [3, 6], [0], [0, 1, 5], [0], [3], [1]]
    
Output: 4
Explanation: The longest path in the graph is from vertices 2 to vertices 6 (2 -> 0 -> 3 -> 1 -> 6).
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T16:33:37.515Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/diameter-of-a-graph/1)