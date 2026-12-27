class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
       while(x<100){
           int reqtime;
           if(x<70){
               reqtime=fastRate;
           }else{
               reqtime=slowRate;
           }
           if(t<reqtime){
               break;
           }
           t=t-reqtime;
           x++;
       } 
        return x;
    }
}