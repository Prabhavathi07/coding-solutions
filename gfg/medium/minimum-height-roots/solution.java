class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        // Code here
int n=adj.size();
ArrayList<Integer> ans=new ArrayList<>();
if(n<=2){
    for(int i=0;i<n;i++)
        ans.add(i);
        return ans;
    }
    int[] degree=new int[n];
    Queue<Integer> q=new LinkedList<>();
    for(int i=0;i<n;i++){
        degree[i]=adj.get(i).size();
        if(degree[i]==1)
        q.add(i);
    }
    while(n>2){
        int size=q.size();
        n-=size;
    while(size-->0){
        int u=q.poll();
        for(int v:adj.get(u)){
            degree[v]--;
            if(degree[v]==1)
            q.add(v);
        }
    }
    }
    while(!q.isEmpty())
        ans.add(q.poll());
    
return ans;
}
}