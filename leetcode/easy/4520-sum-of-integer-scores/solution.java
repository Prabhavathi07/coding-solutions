class Solution {
    public int scoresSum(int[] nums) {
        int total=0;
        for(int num: nums){
            int[] freq=new int[10];
            while(num>0){
                int digit=num%10;
                freq[digit]++;
                num=num/10;
            }
            for(int i=0;i<10;i++){
                if(freq[i]>=2){
                    total+=i*freq[i];
                }
            }
        }
        return total;
    }
}