# Reachable Rooms

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a directed graph with  **n**  rooms and unidirectional gates represented by a 2D array  **gates[][]**, where each gate connects one room to another, find the number of rooms that are reachable from all other rooms.

A room is considered  **reachable**  from another room if there exists a direct gate or a path consisting of one or more gates connecting them.

Return the total number of rooms that can be reached from every other room.

 **Examples:** 

```
Input: n = 5, gates[][] = [[1, 2], [2, 3], [3, 4], [4, 3], [5, 4]]
Output: 2
Explanation: Vertices 3 and 4 are reachable from all rooms.
 
Rooms 3 and 4 form a cycle, so each of them is reachable from the other. Also, rooms 1, 2, and 5 can reach this group of rooms. 
```

```
Input: n = 2, gates[][] = [[1, 2]]
Output: 1
Explanation: There is a directed gate from room 1 to room 2. Therefore, room 2 is reachable from every other room, whereas room 1 is not reachable from room 2. Hence, the answer is 1.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T02:20:57.593Z  

```java
class Solution {
    int reachableRooms(int n, int gates[][]) {
        // code here
  ArrayList<ArrayList<Integer>> g=new ArrayList<>();
  ArrayList<ArrayList<Integer>> rev=new ArrayList<>();
  for(int i=0;i<n;i++){
      g.add(new ArrayList<>());
      rev.add(new ArrayList<>());
  }
  for(int[] e: gates){
      int u=e[0]-1,v=e[1]-1;
      g.get(u).add(v);
      rev.get(v).add(u);
  }
  boolean []vis=new boolean[n];
  int[] idx=new int[n];
  ArrayList<Integer> order=new ArrayList<>();
  for(int s=0;s<n;s++){
      if(vis[s]) continue;
      Stack<Integer> st=new Stack<>();
      st.push(s);
      vis[s]=true;
      while(!st.isEmpty()){
          int u=st.peek();
          if(idx[u]<g.get(u).size())
          {
              int v=g.get(u).get(idx[u]++);
              if(!vis[v]){
                  vis[v]=true;
                  st.push(v);
              }
          }else{
              order.add(st.pop());
          }
      }
  }
  int[] comp=new int[n];
  Arrays.fill(comp,-1);
  ArrayList<Integer> size=new ArrayList<>();
  int id=0;
  for(int i=n-1;i>=0;i--){
      int s=order.get(i);
      if(comp[s]!=-1) continue;
      Queue<Integer> q=new LinkedList<>();
      q.add(s);
      comp[s]=id;
      int count=0;
      while(!q.isEmpty()){
          int u=q.poll();
          count++;
          for(int v : rev.get(u)){
              if(comp[v]==-1){
                  comp[v]=id;
                  q.add(v);
              }
          }
      }
      size.add(count);
      id++;
  }
  boolean[] out=new boolean[id];
  for(int u=0;u<n;u++){
      for(int v : g.get(u)){
          if(comp[u]!=comp[v])
          out[comp[u]]=true;
      }
  }
  int ans=0,sinks=0;
  for(int i=0;i<id;i++){
      if(!out[i]){
          sinks++;
          ans=size.get(i);
      }
  }
  return sinks==1 ?ans : 0;
    }
}
  
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/kill-captain-america0228/1)