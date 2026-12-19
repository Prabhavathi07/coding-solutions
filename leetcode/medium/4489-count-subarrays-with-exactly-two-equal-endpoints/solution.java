class Solution {
    public int countSubarrays(int[] nums) {
       int[] a=nums.clone();
        Arrays.sort(a);
        int c=0;
        for(int i=1;i<a.length;i++){
            if(a[i]==a[i-1]){
                c++;
            }
        }
        return c;
    }
}