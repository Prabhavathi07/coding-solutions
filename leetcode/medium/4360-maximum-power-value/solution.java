class Solution {
    public int maximumPowerValue(int n) {
        int MOD=1000000007;
        int t=n;
        if(t<=2){
            return 1;
        }
        int low=1;
        int high=t-1;
        while(low<high){
            int mid=low+(high-low)/2;
            double a=(t-mid)*Math.log(mid);
            double b=(t-mid-1)*Math.log(mid+1);
            if(a<b){
                low=mid+1;
            }else{
                high=mid;
            }
        }
        long x=low;
        long y=t-x;
        long ans=1;
        while(y>0){
            if(y%2==1){
                ans=(ans*x)%MOD;
            }
            x=(x*x)%MOD;
            y=y/2;
        }
        return (int)ans;
    }
}