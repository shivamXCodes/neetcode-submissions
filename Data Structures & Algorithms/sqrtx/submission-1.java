class Solution {
    public int mySqrt(int x) {
        long max=0;
        while(max*max<=x){
            max++;
        }
        return (int)max-1;
    }
}