class Solution {
    public int longestValidSubarray(int[] nums) {
        int n=nums.length;
        int max=0;
        int[] v=nums;
        for(int i=0;i<n;i++){
            long s=0;
            HashSet<Integer> set=new HashSet<>();
            for(int j=i;j<n;j++){
                s+=v[j];
                set.add(v[j]);
                int len=j-i+1;
                if(s%len==0){
                    long avg=s/len;
                    if(!set.contains((int)avg)){
                        max=Math.max(max,len);
                    }
                }
            }
        }
        return max;
    }
}