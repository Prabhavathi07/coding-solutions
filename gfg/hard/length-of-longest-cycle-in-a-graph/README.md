# Longest Cycle in Special Graph

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a directed special graph where each vertex has at most one outgoing edge, find the length of the longest cycle in the graph.  The graph is given as adjacency list  **adj[][]**.

Return -1 if the graph contains no cycle.

 **Examples:** 

```
Input: adj[][] = [[5], [0], [4], [1], [6], [6], [3]]

Output: 5
Explanation: The longest cycle in the graph is: 0 -> 5 -> 6 -> 3 -> 1 -> 0.The cycle contains 5 distinct vertices, so its length is 5.
```

```
Input: adj[][] = [[1], [2], [3], [0], [1], [4], [2], [6]]

Output: 4
Explanation: The longest cycle in the graph is: 0 -> 1 -> 2 -> 3 -> 0. Therefore, the longest cycle has length 4.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T15:34:13.652Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/length-of-longest-cycle-in-a-graph/1)