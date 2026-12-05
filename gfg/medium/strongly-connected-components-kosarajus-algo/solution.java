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