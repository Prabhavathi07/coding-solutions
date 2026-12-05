# Count Strongly Connected Components

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a directed graph with  **V**  vertices labeled from  **0**  to  **V - 1**, represented by an adjacency list  **adj[][]**, find the number of strongly connected components (SCCs) in the graph.

A strongly connected component is a maximal set of vertices in which every vertex is reachable from every other vertex in the same set.

 **Examples:** 

```
Input: adj[][] = [[1], [2], [0, 3], [4], [3, 5], []]
Output: 3
Explanation: The strongly connected components are: {0, 1, 2}, {3, 4} and {5}. Therefore, the total number of SCCs is 3.
 
```

```
Input: adj[][] = [[1], [2], [0]]
Output: 1
Explanation: All of the nodes are connected to each other. So, there's only one SCC.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T09:27:42.819Z  

```java
class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n=adj.size();
        boolean[] vis=new boolean[n];
        ArrayList<Integer> order=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(!vis[i]){
                ArrayDeque<int[]> st=new ArrayDeque<>();
                vis[i]=true;
                st.push(new int[]{i,0});
                while(!st.isEmpty()){
                    int[] cur=st.peek();
                    int u=cur[0];
                    if(cur[1]<adj.get(u).size()){
                        int v=adj.get(u).get(cur[1]);
                        cur[1]++;
                        if(!vis[v]){
                            vis[v]=true;
                            st.push(new int[]{v,0});
                        }
                    }else{
                        order.add(u);
                        st.pop();
                    }
                }
            }
        }
        ArrayList<ArrayList<Integer>> rev=new ArrayList<>();
        for(int i=0;i<n;i++){
            rev.add(new ArrayList<>());
        }
        for(int u=0;u<n;u++){
            for(int v: adj.get(u)){
                rev.get(v).add(u);
            }
        }
        vis=new boolean[n];
        int count=0;
        for(int i=order.size()-1;i>=0;i--){
            int u=order.get(i);
            if(!vis[u]){
                count++;
                ArrayDeque<Integer>st=new ArrayDeque<>();
                st.push(u);
                vis[u]=true;
                while(!st.isEmpty()){
                    int node=st.pop();
                    for(int v:rev.get(node)){
                        if(!vis[v]){
                            vis[v]=true;
                            st.push(v);
                        }
                    }
                }
            }
        }
        return count;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1)