class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        // code here
        int n=adj.size();
        int [] color=new int[n];
        return solve(0,adj,color,m,n);
        
    }
    boolean solve(int node,ArrayList<ArrayList<Integer>> adj,int[] color,int m,int n){
        if(node==n ){
            return true;
        }
        for(int c=1;c<=m;c++){
            boolean safe=true;
            for(int next : adj.get(node)){
                if(color[next]==c){
                    safe=false;
                    break;
                }
            }
                if(safe){
                    color[node]=c;
                    if(solve(node+1,adj,color,m,n)){
                        return true;
                    }
                    color[node]=0;
                }
            }
            return false;
    }
}