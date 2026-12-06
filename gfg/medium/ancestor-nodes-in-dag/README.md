# Ancestor Nodes in DAG

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a Directed Acyclic Graph (DAG) with  **V**  vertices numbered from  **0**  to  **V - 1**, represented as an adjacency list  **adj[][]**, where adj[u] contains all vertices directly reachable from vertex u.

Return a 2D array containing all ancestors of each vertex, sorted in ascending order.

A vertex u is considered an ancestor of vertex v if there exists a directed path from u to v in the graph.

 **Examples:** 

```
Input: adj[][] = [[4], [2], [], [], [1, 3]]

Output: [[], [0, 4], [0, 1, 4], [0, 4], [0]]
Explanation: 
There is no ancestor of 0.
Ancestors of 1 are 0, 4.
Ancestors of 2 are 0, 1, 4.
Ancestors of 3 are 0, 4.
Ancestors of 4 is 0.

```

```
Input: adj[][] = [[1, 2], [2], [3], []]

Output: [[], [0], [0, 1], [0, 1, 2]]
Explanation:
There is no ancestor of 0.
Ancestors of 1 is 0.
Ancestors of 2 are 0, 1.
Ancestors of 3 are 0, 1, 2.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T17:19:36.890Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/ancestor-nodes-in-dag/1)